package com.chaomixian.vflow.core.workflow.module.file

import android.graphics.Bitmap
import java.io.ByteArrayInputStream
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import sun.misc.Unsafe
import kotlin.coroutines.cancellation.CancellationException

class ImageModuleSupportTest {

    @Test
    fun `successful compression passes the output boundary`() {
        requireSuccessfulImageCompression(true)
    }

    @Test
    fun `failed compression aborts the output boundary`() {
        val error = assertThrows(IllegalStateException::class.java) {
            requireSuccessfulImageCompression(false)
        }

        assertEquals("PNG 图像编码失败。", error.message)
    }

    @Test
    fun `image module cancellation is rethrown unchanged`() {
        val cancellation = CancellationException("workflow stopped")

        val thrown = assertThrows(CancellationException::class.java) {
            rethrowImageModuleCancellation(cancellation)
        }

        assertSame(cancellation, thrown)
    }

    @Test
    fun `ordinary image module exception remains available for failure mapping`() {
        rethrowImageModuleCancellation(IllegalStateException("load failed"))
    }

    @Test
    fun `transformed bitmap alias does not recycle the source`() {
        val source = allocateBitmap()
        val recycled = mutableListOf<Bitmap>()

        recycleTransformedBitmap(source, source, recycle = { bitmap: Bitmap -> recycled.add(bitmap) })

        assertEquals(emptyList<Bitmap>(), recycled)
    }

    @Test
    fun `distinct transformed bitmap is recycled`() {
        val source = allocateBitmap()
        val transformed = allocateBitmap()
        val recycled = mutableListOf<Bitmap>()

        recycleTransformedBitmap(source, transformed, recycle = { bitmap: Bitmap -> recycled.add(bitmap) })

        assertEquals(listOf(transformed), recycled)
    }

    @Test
    fun `only finite positive image scale percentages are valid`() {
        listOf(Float.MIN_VALUE, 1f, 100f, Float.MAX_VALUE).forEach {
            assertTrue("expected $it to be valid", isValidImageScalePercent(it))
        }
        listOf(0f, -1f, Float.NaN, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY).forEach {
            assertFalse("expected $it to be invalid", isValidImageScalePercent(it))
        }
    }

    @Test
    fun `image input stream closes when save transaction returns early`() {
        val input = CloseTrackingInputStream()

        val result = useImageInputStream(input) { "create failed" }

        assertEquals("create failed", result)
        assertTrue(input.closed)
    }

    @Test
    fun `image input stream closes when save transaction throws`() {
        val input = CloseTrackingInputStream()
        val failure = IllegalStateException("target open failed")

        val thrown = assertThrows(IllegalStateException::class.java) {
            useImageInputStream(input) { throw failure }
        }

        assertSame(failure, thrown)
        assertTrue(input.closed)
    }

    @Test
    fun `unfinished pending media item is abandoned when transaction returns`() {
        var abandonCalls = 0

        val result = withPendingMediaStoreItem(onAbandon = { abandonCalls++ }) { "open failed" }

        assertEquals("open failed", result)
        assertEquals(1, abandonCalls)
    }

    @Test
    fun `unfinished pending media item is abandoned when transaction throws`() {
        var abandonCalls = 0
        val failure = IllegalStateException("write failed")

        val thrown = assertThrows(IllegalStateException::class.java) {
            withPendingMediaStoreItem(onAbandon = { abandonCalls++ }) { throw failure }
        }

        assertSame(failure, thrown)
        assertEquals(1, abandonCalls)
    }

    @Test
    fun `published media item is not abandoned`() {
        var abandonCalls = 0

        val result = withPendingMediaStoreItem(onAbandon = { abandonCalls++ }) { markPublished: () -> Unit ->
            markPublished()
            "saved"
        }

        assertEquals("saved", result)
        assertEquals(0, abandonCalls)
    }

    @Test
    fun `content mime type supplies format when uri has no extension`() {
        assertEquals(
            "image/png" to "png",
            resolveImageFormat("image/png", "")
        )
    }

    @Test
    fun `content mime type wins when uri extension disagrees`() {
        assertEquals(
            "image/webp" to "webp",
            resolveImageFormat("image/webp", "jpg")
        )
    }

    @Test
    fun `matching uri extension spelling is preserved`() {
        assertEquals(
            "image/jpeg" to "jpeg",
            resolveImageFormat("image/jpeg", "jpeg")
        )
    }

    @Test
    fun `known uri extension is used when content mime type is unavailable`() {
        assertEquals(
            "image/png" to "png",
            resolveImageFormat(null, "png")
        )
    }

    @Test
    fun `unknown image format falls back to a consistent jpeg pair`() {
        assertEquals(
            "image/jpeg" to "jpeg",
            resolveImageFormat(null, "")
        )
    }

    private fun allocateBitmap(): Bitmap = unsafe.allocateInstance(Bitmap::class.java) as Bitmap

    private fun resolveImageFormat(
        contentMimeType: String?,
        uriExtension: String?
    ): Pair<String, String> = resolveImageMimeTypeAndExtension(
        contentMimeType = contentMimeType,
        uriExtension = uriExtension,
        mimeTypeFromExtension = { extension: String -> MIME_TYPES_BY_EXTENSION[extension] },
        extensionFromMimeType = { mimeType: String -> EXTENSIONS_BY_MIME_TYPE[mimeType] }
    )

    private class CloseTrackingInputStream : ByteArrayInputStream(byteArrayOf()) {
        var closed = false

        override fun close() {
            closed = true
            super.close()
        }
    }

    private companion object {
        val MIME_TYPES_BY_EXTENSION = mapOf(
            "jpeg" to "image/jpeg",
            "jpg" to "image/jpeg",
            "png" to "image/png",
            "webp" to "image/webp"
        )
        val EXTENSIONS_BY_MIME_TYPE = mapOf(
            "image/jpeg" to "jpg",
            "image/png" to "png",
            "image/webp" to "webp"
        )
        val unsafe: Unsafe = Unsafe::class.java.getDeclaredField("theUnsafe").run {
            isAccessible = true
            get(null) as Unsafe
        }
    }
}
