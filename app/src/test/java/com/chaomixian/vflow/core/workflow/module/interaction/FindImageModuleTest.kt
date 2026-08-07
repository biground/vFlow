package com.chaomixian.vflow.core.workflow.module.interaction

import android.graphics.Bitmap
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import sun.misc.Unsafe
import kotlin.random.Random

class FindImageModuleTest {

    @Test
    fun `successful editor jpeg compression passes the publication boundary`() {
        requireSuccessfulFindImageEditorCompression(true)
    }

    @Test
    fun `failed editor jpeg compression aborts publication`() {
        val error = assertThrows(IllegalStateException::class.java) {
            requireSuccessfulFindImageEditorCompression(false)
        }

        assertEquals("JPEG 图像编码失败。", error.message)
    }

    @Test
    fun `identity editor bitmap is recycled once`() {
        val bitmap = allocateBitmap()
        val recycled = mutableListOf<Bitmap>()

        releaseFindImageEditorBitmaps(bitmap, bitmap, recycle = { value: Bitmap -> recycled.add(value) })

        assertEquals(listOf(bitmap), recycled)
    }

    @Test
    fun `scaled editor bitmap is recycled before its source`() {
        val source = allocateBitmap()
        val scaled = allocateBitmap()
        val recycled = mutableListOf<Bitmap>()

        releaseFindImageEditorBitmaps(source, scaled, recycle = { value: Bitmap -> recycled.add(value) })

        assertEquals(listOf(scaled, source), recycled)
    }

    @Test
    fun `destroy cancels active editor work`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val started = CompletableDeferred<Unit>()
        val cancelled = CompletableDeferred<Unit>()
        val holder = unsafe.allocateInstance(FindImageModuleUIProvider.ViewHolder::class.java)
            as FindImageModuleUIProvider.ViewHolder
        holder.scope = scope

        scope.launch {
            started.complete(Unit)
            try {
                awaitCancellation()
            } finally {
                cancelled.complete(Unit)
            }
        }
        withTimeout(1_000) { started.await() }

        try {
            holder.onDestroy()

            withTimeout(1_000) { cancelled.await() }
            assertTrue(scope.coroutineContext[Job]?.isCancelled == true)
        } finally {
            scope.cancel()
        }
    }

    @Test
    fun `nms keeps stable best matches and the existing strict overlap boundary`() {
        val best = MatchResult(0, 0, 10, 10, 0.1)
        val tiedOverlap = MatchResult(1, 1, 10, 10, 0.1)
        val overlap = MatchResult(7, 7, 10, 10, 0.15)
        val strictBoundary = MatchResult(8, 0, 10, 10, 0.2)

        val result = suppressOverlappingFindImageMatches(
            listOf(best, tiedOverlap, strictBoundary, overlap),
            templateWidth = 10,
            templateHeight = 10,
        )

        assertEquals(listOf(best, strictBoundary), result)
    }

    @Test
    fun `nms spatial lookup stays equivalent to the legacy removal algorithm`() {
        val random = Random(158)

        listOf(1 to 1, 2 to 3, 8 to 8, 10 to 7).forEach { (width, height) ->
            val matches = List(500) {
                MatchResult(
                    x = random.nextInt(101),
                    y = random.nextInt(101),
                    width = width,
                    height = height,
                    diffRatio = random.nextInt(8) / 10.0,
                )
            }

            assertEquals(
                referenceFindImageNms(matches, width, height),
                suppressOverlappingFindImageMatches(matches, width, height),
            )
        }
    }

    @Test
    fun `quick check sums the four corners and center without changing their values`() {
        val source = IntArray(5 * 5).apply {
            this[1 * 5 + 1] = 0x00FF0000
            this[1 * 5 + 3] = 0x0000FF00
            this[3 * 5 + 1] = 0x000000FF
        }

        val totalDiff = findImageQuickCheckDiff(
            sourcePixels = source,
            sourceWidth = 5,
            templatePixels = IntArray(3 * 3),
            templateWidth = 3,
            templateHeight = 3,
            offsetX = 1,
            offsetY = 1
        )

        assertEquals(255 * 3, totalDiff)
    }

    @Test
    fun `one pixel template keeps the existing five repeated samples`() {
        val totalDiff = findImageQuickCheckDiff(
            sourcePixels = intArrayOf(0x00FF0000),
            sourceWidth = 1,
            templatePixels = intArrayOf(0),
            templateWidth = 1,
            templateHeight = 1,
            offsetX = 0,
            offsetY = 0
        )

        assertEquals(255 * 5, totalDiff)
    }

    @Test
    fun `failed screen acquisition still releases the template`() {
        val template = allocateBitmap()
        val released = mutableListOf<Bitmap>()

        releaseFindImageBitmaps(template, null, recycle = { bitmap: Bitmap -> released.add(bitmap) })

        assertEquals(listOf(template), released)
    }

    @Test
    fun `completed screen acquisition releases both bitmaps in reverse order`() {
        val template = allocateBitmap()
        val screen = allocateBitmap()
        val released = mutableListOf<Bitmap>()

        releaseFindImageBitmaps(template, screen, recycle = { bitmap: Bitmap -> released.add(bitmap) })

        assertEquals(listOf(screen, template), released)
    }

    private fun allocateBitmap(): Bitmap = unsafe.allocateInstance(Bitmap::class.java) as Bitmap

    private fun referenceFindImageNms(
        matches: List<MatchResult>,
        templateWidth: Int,
        templateHeight: Int,
    ): List<MatchResult> {
        val sorted = matches.sortedBy { it.diffRatio }.toMutableList()
        val result = mutableListOf<MatchResult>()
        while (sorted.isNotEmpty()) {
            val best = sorted.removeAt(0)
            result.add(best)
            sorted.removeAll { other ->
                kotlin.math.abs(best.x - other.x) < templateWidth * 0.8 &&
                    kotlin.math.abs(best.y - other.y) < templateHeight * 0.8
            }
        }
        return result.sortedBy { it.diffRatio }
    }

    private companion object {
        val unsafe: Unsafe = Unsafe::class.java.getDeclaredField("theUnsafe").run {
            isAccessible = true
            get(null) as Unsafe
        }
    }
}
