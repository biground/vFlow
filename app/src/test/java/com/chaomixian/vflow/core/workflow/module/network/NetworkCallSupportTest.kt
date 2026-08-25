package com.chaomixian.vflow.core.workflow.module.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import okhttp3.OkHttpClient
import okhttp3.Request
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.ServerSocket
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread

class NetworkCallSupportTest {

    @Test
    fun `response snapshot preserves status headers and body`() {
        val client = OkHttpClient()
        val server = ServerSocket(0)
        val serverThread = thread(isDaemon = true) {
            server.accept().use { socket ->
                val reader = socket.getInputStream().bufferedReader()
                while (!reader.readLine().isNullOrEmpty()) Unit

                val body = "hello".toByteArray()
                socket.getOutputStream().apply {
                    write("HTTP/1.1 201 Created\r\n".toByteArray())
                    write("X-Test: snapshot\r\n".toByteArray())
                    write("Content-Length: ${body.size}\r\n".toByteArray())
                    write("Connection: close\r\n\r\n".toByteArray())
                    write(body)
                    flush()
                }
            }
        }

        try {
            val snapshot = runBlocking {
                client.newCall(
                    Request.Builder()
                        .url("http://127.0.0.1:${server.localPort}/snapshot")
                        .build()
                ).awaitResponseSnapshot()
            }

            assertEquals(201, snapshot.code)
            assertEquals("Created", snapshot.message)
            assertTrue(snapshot.isSuccessful)
            assertEquals("snapshot", snapshot.headers["X-Test"])
            assertEquals("hello", snapshot.body)
        } finally {
            server.close()
            serverThread.join(1_000)
            closeClient(client)
        }
    }

    @Test
    fun `cancelling coroutine cancels in flight call`() {
        val client = OkHttpClient.Builder()
            .callTimeout(0, TimeUnit.MILLISECONDS)
            .build()
        val server = ServerSocket(0)
        val requestReceived = CountDownLatch(1)
        val releaseServer = CountDownLatch(1)
        val serverThread = thread(isDaemon = true) {
            server.accept().use { socket ->
                val reader = socket.getInputStream().bufferedReader()
                while (!reader.readLine().isNullOrEmpty()) Unit
                requestReceived.countDown()
                releaseServer.await(5, TimeUnit.SECONDS)
            }
        }
        val call = client.newCall(
            Request.Builder()
                .url("http://127.0.0.1:${server.localPort}/wait")
                .build()
        )

        try {
            runBlocking {
                val request = async(Dispatchers.IO) { call.awaitResponseSnapshot() }
                assertTrue(requestReceived.await(2, TimeUnit.SECONDS))
                request.cancel()
                withTimeout(1_000) { request.join() }
                assertTrue(request.isCancelled)
            }

            assertTrue(call.isCanceled())
        } finally {
            releaseServer.countDown()
            server.close()
            serverThread.join(1_000)
            closeClient(client)
        }
    }

    private fun closeClient(client: OkHttpClient) {
        client.connectionPool.evictAll()
        client.dispatcher.executorService.shutdownNow()
    }
}
