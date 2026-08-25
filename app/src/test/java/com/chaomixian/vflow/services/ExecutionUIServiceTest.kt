package com.chaomixian.vflow.services

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExecutionUIServiceTest {

    @Test
    fun limitQuickViewContentForIntent_keepsShortContent() {
        val content = "hello"

        assertEquals(
            content,
            ExecutionUIService.limitQuickViewContentForIntent(content) { limit, total ->
                "[truncated $limit/$total]"
            }
        )
    }

    @Test
    fun limitQuickViewContentForIntent_truncatesLongContent() {
        val content = "a".repeat(50_001)
        val limited = ExecutionUIService.limitQuickViewContentForIntent(content) { limit, total ->
            "[truncated $limit/$total]"
        }

        assertTrue(limited.startsWith("a".repeat(50_000)))
        assertTrue(!limited.startsWith("a".repeat(50_001)))
        assertTrue(limited.contains("[truncated 50000/50001]"))
    }

    @Test
    fun pendingRequests_completeIndependentlyByRequestId() = runBlocking {
        val first = CompletableDeferred<Any?>()
        val second = CompletableDeferred<Any?>()
        ExecutionUIService.registerPendingRequest("first", first)
        ExecutionUIService.registerPendingRequest("second", second)

        assertTrue(ExecutionUIService.completePendingRequest("second", "second-result"))
        assertEquals("second-result", second.await())
        assertFalse(first.isCompleted)

        assertTrue(ExecutionUIService.completePendingRequest("first", "first-result"))
        assertEquals("first-result", first.await())
    }

    @Test
    fun cancelledPendingRequest_isRemovedBeforeLateResult() {
        val pending = CompletableDeferred<Any?>()
        ExecutionUIService.registerPendingRequest("cancelled", pending)

        pending.cancel()

        assertFalse(ExecutionUIService.completePendingRequest("cancelled", "late-result"))
    }
}
