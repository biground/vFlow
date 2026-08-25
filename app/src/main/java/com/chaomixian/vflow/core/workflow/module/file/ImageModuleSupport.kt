package com.chaomixian.vflow.core.workflow.module.file

import android.graphics.Bitmap
import java.io.InputStream
import java.util.Locale
import kotlin.coroutines.cancellation.CancellationException

internal fun resolveImageMimeTypeAndExtension(
    contentMimeType: String?,
    uriExtension: String?,
    mimeTypeFromExtension: (String) -> String?,
    extensionFromMimeType: (String) -> String?
): Pair<String, String> {
    val extension = uriExtension
        ?.lowercase(Locale.ROOT)
        ?.takeIf { it.isNotBlank() }
    val extensionMimeType = extension
        ?.let(mimeTypeFromExtension)
        ?.lowercase(Locale.ROOT)
        ?.takeIf { it.startsWith("image/") }
    val normalizedContentMimeType = contentMimeType
        ?.lowercase(Locale.ROOT)
        ?.takeIf { it.startsWith("image/") }

    if (normalizedContentMimeType != null) {
        val resolvedExtension = extension?.takeIf {
            extensionMimeType == normalizedContentMimeType
        } ?: extensionFromMimeType(normalizedContentMimeType)
            ?.lowercase(Locale.ROOT)
            ?.takeIf { it.isNotBlank() }
        if (resolvedExtension != null) return normalizedContentMimeType to resolvedExtension
    }

    if (extension != null && extensionMimeType != null) {
        return extensionMimeType to extension
    }
    return "image/jpeg" to "jpeg"
}

internal inline fun <T> useImageInputStream(
    inputStream: InputStream,
    block: (InputStream) -> T
): T = inputStream.use(block)

internal inline fun <T> withPendingMediaStoreItem(
    onAbandon: () -> Unit,
    block: (markPublished: () -> Unit) -> T
): T {
    var published = false
    return try {
        block { published = true }
    } finally {
        if (!published) onAbandon()
    }
}

internal fun requireSuccessfulImageCompression(compressed: Boolean) {
    check(compressed) { "PNG 图像编码失败。" }
}

internal fun rethrowImageModuleCancellation(error: Exception) {
    if (error is CancellationException) throw error
}

internal fun isValidImageScalePercent(scalePercent: Float): Boolean =
    scalePercent.isFinite() && scalePercent > 0f

internal fun recycleTransformedBitmap(
    source: Bitmap,
    transformed: Bitmap,
    recycle: (Bitmap) -> Unit = { it.recycle() }
) {
    if (transformed !== source) recycle(transformed)
}
