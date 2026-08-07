package com.chaomixian.vflow.core.workflow.module.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import okhttp3.OkHttpClient
import okhttp3.Request
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.ServerSocket
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread

class GetIpAddressModuleTest {

    @Test
    fun `external IP request returns body only for HTTP 200`() {
        assertEquals("203.0.113.7", requestResponse("200 OK", "203.0.113.7"))
        assertNull(requestResponse("503 Service Unavailable", "unavailable"))
    }

    @Test
    fun `cancelling external IP request cancels in-flight call`() {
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
                .url("http://127.0.0.1:${server.localPort}/external-ip")
                .build()
        )

        try {
            runBlocking {
                val request = async<String?>(Dispatchers.IO) { fetchExternalIpAddress(call) }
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

    private fun requestResponse(status: String, body: String): String? {
        val client = OkHttpClient()
        val server = ServerSocket(0)
        val serverThread = thread(isDaemon = true) {
            server.accept().use { socket ->
                val reader = socket.getInputStream().bufferedReader()
                while (!reader.readLine().isNullOrEmpty()) Unit

                val bytes = body.toByteArray()
                socket.getOutputStream().apply {
                    write("HTTP/1.1 $status\r\n".toByteArray())
                    write("Content-Length: ${bytes.size}\r\n".toByteArray())
                    write("Connection: close\r\n\r\n".toByteArray())
                    write(bytes)
                    flush()
                }
            }
        }
        val call = client.newCall(
            Request.Builder()
                .url("http://127.0.0.1:${server.localPort}/external-ip")
                .build()
        )

        return try {
            runBlocking { fetchExternalIpAddress(call) }
        } finally {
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
