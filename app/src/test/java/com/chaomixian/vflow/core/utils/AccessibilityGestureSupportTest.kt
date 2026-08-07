package com.chaomixian.vflow.core.utils

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AccessibilityGestureSupportTest {

    @Test
    fun `synchronous dispatch rejection returns false without a callback`() = runBlocking {
        val result = withTimeout<Boolean>(1_000) {
            awaitGestureDispatch { _: (Boolean) -> Unit -> false }
        }

        assertFalse(result)
    }

    @Test
    fun `accepted dispatch waits for completion callback`() = runBlocking {
        val callback = CompletableDeferred<(Boolean) -> Unit>()
        val result = async<Boolean> {
            awaitGestureDispatch { complete: (Boolean) -> Unit ->
                callback.complete(complete)
                true
            }
        }

        val complete = withTimeout(1_000) { callback.await() }
        assertFalse(result.isCompleted)
        complete(true)

        assertTrue(withTimeout(1_000) { result.await() })
    }

    @Test
    fun `accepted dispatch returns false for cancellation callback`() = runBlocking {
        val callback = CompletableDeferred<(Boolean) -> Unit>()
        val result = async<Boolean> {
            awaitGestureDispatch { complete: (Boolean) -> Unit ->
                callback.complete(complete)
                true
            }
        }

        val complete = withTimeout(1_000) { callback.await() }
        complete(false)

        assertFalse(withTimeout(1_000) { result.await() })
    }
}
