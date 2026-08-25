package com.chaomixian.vflow.data.repository.api

import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.ServerSocket
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread

class RepositoryApiClientTest {

    @Test
    fun failedResponseReleasesConnection() {
        val client = repositoryClient()
        client.connectionPool.evictAll()
        val server = ServerSocket(0)
        val responseWritten = CountDownLatch(1)
        val releaseServer = CountDownLatch(1)
        val serverThread = thread(isDaemon = true) {
            server.accept().use { socket ->
                val reader = socket.getInputStream().bufferedReader()
                while (!reader.readLine().isNullOrEmpty()) Unit

                val body = "failure".toByteArray()
                socket.getOutputStream().apply {
                    write(
                        "HTTP/1.1 500 Internal Server Error\r\n".toByteArray()
                    )
                    write("Content-Length: ${body.size}\r\n".toByteArray())
                    write("Connection: keep-alive\r\n\r\n".toByteArray())
                    write(body)
                    flush()
                }
                responseWritten.countDown()
                releaseServer.await(5, TimeUnit.SECONDS)
            }
        }

        try {
            val result = runBlocking {
                RepositoryApiClient.downloadWorkflowRaw(
                    "http://127.0.0.1:${server.localPort}/failure"
                )
            }

            assertTrue(result.isFailure)
            assertTrue(responseWritten.await(1, TimeUnit.SECONDS))
            assertEquals(
                "The completed call must not keep an active pooled connection",
                client.connectionPool.connectionCount(),
                client.connectionPool.idleConnectionCount()
            )
        } finally {
            releaseServer.countDown()
            server.close()
            serverThread.join(1_000)
            client.connectionPool.evictAll()
        }
    }

    private fun repositoryClient(): OkHttpClient {
        return RepositoryApiClient::class.java.getDeclaredField("client").run {
            isAccessible = true
            get(null) as OkHttpClient
        }
    }
}
