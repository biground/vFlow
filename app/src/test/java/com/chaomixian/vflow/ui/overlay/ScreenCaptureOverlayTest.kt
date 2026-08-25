package com.chaomixian.vflow.ui.overlay

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.fail
import org.junit.Test

class ScreenCaptureOverlayTest {

    @Test
    fun `second overlay removal runs after first failure`() {
        val removals = mutableListOf<String>()

        removeScreenCaptureOverlayViews(
            removeFab = {
                removals += "fab"
                throw IllegalArgumentException("view is not attached")
            },
            removeCrop = { removals += "crop" },
        )

        assertEquals(listOf("fab", "crop"), removals)
    }

    @Test
    fun `normal result is returned after cleanup`() = runBlocking {
        var cleanupCalls = 0

        val result = awaitScreenCaptureOverlayResult<String>(
            awaitResult = { "captured" },
            cleanup = { cleanupCalls++ },
        )

        assertEquals("captured", result)
        assertEquals(1, cleanupCalls)
    }

    @Test
    fun `caller cancellation cleans up and remains cancellation`() = runBlocking {
        var cleanupCalls = 0
        val started = CompletableDeferred<Unit>()
        val awaitResult: suspend () -> Nothing = {
            started.complete(Unit)
            awaitCancellation()
        }
        val operation: Deferred<Nothing> = async {
            awaitScreenCaptureOverlayResult<Nothing>(
                awaitResult = awaitResult,
                cleanup = { cleanupCalls++ },
            )
        }
        started.await()
        val cancellation = CancellationException("editor destroyed")

        operation.cancel(cancellation)
        val thrown = try {
            operation.await()
            fail("Expected caller cancellation")
            null
        } catch (error: CancellationException) {
            error
        }

        assertEquals("editor destroyed", thrown?.message)
        assertEquals(1, cleanupCalls)
    }

    @Test
    fun `failure before waiting is rethrown after cleanup`() = runBlocking {
        var cleanupCalls = 0
        val failure = IllegalStateException("cannot show overlay")

        val thrown = try {
            awaitScreenCaptureOverlayResult<Unit>(
                awaitResult = { throw failure },
                cleanup = { cleanupCalls++ },
            )
            fail("Expected setup failure")
            null
        } catch (error: IllegalStateException) {
            error
        }

        assertSame(failure, thrown)
        assertEquals(1, cleanupCalls)
    }
}
