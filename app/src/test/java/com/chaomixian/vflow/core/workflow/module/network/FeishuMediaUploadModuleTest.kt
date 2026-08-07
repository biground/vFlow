package com.chaomixian.vflow.core.workflow.module.network

import java.io.ByteArrayInputStream
import java.io.InputStream
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class FeishuMediaUploadModuleTest {

    @Test
    fun `parse feishu media upload response extracts code msg and file token`() {
        val parsed = parseFeishuMediaUploadResponse(
            """
            {
              "code": 0,
              "msg": "success",
              "data": {
                "file_token": "file-token-123"
              }
            }
            """.trimIndent()
        )

        assertNotNull(parsed)
        assertEquals(0, parsed?.code)
        assertEquals("success", parsed?.msg)
        assertEquals("file-token-123", parsed?.fileToken)
    }

    @Test
    fun `parse feishu media upload response tolerates missing data`() {
        val parsed = parseFeishuMediaUploadResponse(
            """
            {
              "code": 999,
              "msg": "bad request"
            }
            """.trimIndent()
        )

        assertNotNull(parsed)
        assertEquals(999, parsed?.code)
        assertEquals("bad request", parsed?.msg)
        assertEquals("", parsed?.fileToken)
    }

    @Test
    fun `parse feishu media upload response returns null for invalid json`() {
        assertNull(parseFeishuMediaUploadResponse("not-json"))
    }

    @Test
    fun `bounded media read preserves bytes at the size limit`() {
        val bytes = byteArrayOf(1, 2, 3, 4)

        val result = readInputStreamWithinLimit(ByteArrayInputStream(bytes), bytes.size)

        assertArrayEquals(bytes, result)
    }

    @Test
    fun `bounded media read stops after detecting the first excess byte`() {
        val input = CountingInputStream(ByteArray(100) { it.toByte() })

        val result = readInputStreamWithinLimit(input, maxBytes = 4)

        assertNull(result)
        assertEquals(5, input.bytesRead)
    }

    private class CountingInputStream(
        private val bytes: ByteArray
    ) : InputStream() {
        private var index = 0
        var bytesRead = 0
            private set

        override fun read(): Int {
            if (index >= bytes.size) return -1
            bytesRead++
            return bytes[index++].toInt() and 0xff
        }

        override fun read(buffer: ByteArray, offset: Int, length: Int): Int {
            if (index >= bytes.size) return -1
            val count = minOf(length, bytes.size - index)
            bytes.copyInto(buffer, offset, index, index + count)
            index += count
            bytesRead += count
            return count
        }
    }
}
