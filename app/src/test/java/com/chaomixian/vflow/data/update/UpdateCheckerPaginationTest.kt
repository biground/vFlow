package com.chaomixian.vflow.data.update

import com.sun.net.httpserver.HttpServer
import okhttp3.OkHttpClient
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.InetSocketAddress

class UpdateCheckerPaginationTest {

    @Test
    fun fetchAllReleasePagesFollowsNextLink() {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val baseUrl = "http://127.0.0.1:${server.address.port}/releases"
        val requests = mutableListOf<String>()
        server.createContext("/releases") { exchange ->
            requests += exchange.requestURI.toString()
            val secondPage = exchange.requestURI.query?.contains("page=2") == true
            val body = releasePage(if (secondPage) "v1.0.0" else "v2.0.0")
            if (!secondPage) {
                exchange.responseHeaders.add(
                    "Link",
                    "<$baseUrl?page=2&per_page=100>; rel=\"next\", " +
                        "<$baseUrl?page=2&per_page=100>; rel=\"last\""
                )
            }
            val bytes = body.toByteArray()
            exchange.sendResponseHeaders(200, bytes.size.toLong())
            exchange.responseBody.use { it.write(bytes) }
        }
        server.start()
        val client = OkHttpClient()

        try {
            val result = UpdateChecker.fetchAllReleasePages(baseUrl, client)

            assertEquals(
                listOf("v2.0.0", "v1.0.0"),
                result.getOrThrow().map(GitHubRelease::tagName)
            )
            assertEquals(2, requests.size)
            assertTrue(requests.first().contains("per_page=100"))
        } finally {
            client.connectionPool.evictAll()
            client.dispatcher.executorService.shutdown()
            server.stop(0)
        }
    }

    @Test
    fun nullableReleaseFieldsMapToEmptyStrings() {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val baseUrl = "http://127.0.0.1:${server.address.port}/releases"
        server.createContext("/releases") { exchange ->
            val bytes = nullReleasePage().toByteArray()
            exchange.sendResponseHeaders(200, bytes.size.toLong())
            exchange.responseBody.use { it.write(bytes) }
        }
        server.start()
        val client = OkHttpClient()

        try {
            val release = UpdateChecker.fetchAllReleasePages(baseUrl, client)
                .getOrThrow()
                .single()

            assertEquals("", release.name)
            assertEquals("", release.body)
            assertEquals("", release.publishedAt)
        } finally {
            client.connectionPool.evictAll()
            client.dispatcher.executorService.shutdown()
            server.stop(0)
        }
    }

    private fun releasePage(tag: String): String = """
        [
          {
            "tag_name": "$tag",
            "name": "$tag",
            "body": "notes",
            "prerelease": false,
            "published_at": "2026-01-01T00:00:00Z",
            "html_url": "https://example.com/$tag"
          }
        ]
    """.trimIndent()

    private fun nullReleasePage(): String = """
        [
          {
            "tag_name": "v1.0.0",
            "name": null,
            "body": null,
            "prerelease": false,
            "published_at": null,
            "html_url": "https://example.com/v1.0.0"
          }
        ]
    """.trimIndent()
}
