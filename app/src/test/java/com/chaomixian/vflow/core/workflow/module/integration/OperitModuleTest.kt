package com.chaomixian.vflow.core.workflow.module.integration

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import kotlin.coroutines.cancellation.CancellationException

class OperitModuleTest {

    @Test
    fun `Operit cancellation is rethrown unchanged`() {
        val cancellation = CancellationException("workflow stopped")

        val thrown = assertThrows(CancellationException::class.java) {
            rethrowOperitCancellation(cancellation)
        }

        assertSame(cancellation, thrown)
    }

    @Test
    fun `ordinary Operit exception remains available for failure mapping`() {
        rethrowOperitCancellation(IllegalStateException("receiver registration failed"))
    }

    @Test
    fun `explicit Operit request ID is preserved`() {
        var generated = false

        val requestId = resolveOperitRequestId("caller-id", waitForResult = true) {
            generated = true
            "generated-id"
        }

        assertEquals("caller-id", requestId)
        assertFalse(generated)
    }

    @Test
    fun `blank waiting Operit request gets a correlation ID`() {
        val requestId = resolveOperitRequestId("   ", waitForResult = true) { "generated-id" }

        assertEquals("generated-id", requestId)
    }

    @Test
    fun `blank fire and forget Operit request stays blank`() {
        var generated = false

        val requestId = resolveOperitRequestId("", waitForResult = false) {
            generated = true
            "generated-id"
        }

        assertEquals("", requestId)
        assertFalse(generated)
    }

    @Test
    fun `Operit result request ID matches exactly`() {
        assertTrue(matchesOperitResultRequestId("expected-id", "expected-id"))
        assertFalse(matchesOperitResultRequestId("expected-id", "other-id"))
        assertFalse(matchesOperitResultRequestId("", "other-id"))
    }

    @Test
    fun `Operit timeout callback runs timeout action`() {
        var timedOut = false
        val timeout = OperitTimeoutHandle(
            onTimeout = { timedOut = true },
            removeCallback = { _: Runnable -> }
        )

        timeout.callback.run()

        assertTrue(timedOut)
    }

    @Test
    fun `cancelling Operit timeout removes the same callback`() {
        var removedCallback: Runnable? = null
        val timeout = OperitTimeoutHandle(
            onTimeout = {},
            removeCallback = { callback: Runnable -> removedCallback = callback }
        )

        timeout.cancel()

        assertSame(timeout.callback, removedCallback)
    }

    @Test
    fun `concurrent Operit completion paths clean receiver once`() {
        val cleanup = OperitReceiverCleanup()
        val attempts = 8
        val ready = CountDownLatch(attempts)
        val start = CountDownLatch(1)
        val calls = AtomicInteger()
        val action: () -> Unit = { calls.incrementAndGet() }
        val executor = Executors.newFixedThreadPool(attempts)

        try {
            val futures = List(attempts) {
                executor.submit(Runnable {
                    ready.countDown()
                    start.await()
                    cleanup.clean(action)
                })
            }
            assertTrue(ready.await(5, TimeUnit.SECONDS))
            start.countDown()
            futures.forEach { it.get(5, TimeUnit.SECONDS) }
        } finally {
            executor.shutdownNow()
        }

        assertEquals(1, calls.get())
    }

    @Test
    fun `Operit receiver initialization completes before request dispatch`() = runBlocking {
        val registered = CompletableDeferred<Unit>()
        val response = CompletableDeferred<String>()

        val actual = awaitOperitResultAfterReceiverRegistration(
            waitForResult = {
                registered.complete(Unit)
                response.await()
            },
            sendRequest = {
                assertTrue(registered.isCompleted)
                response.complete("reply")
            }
        )

        assertEquals("reply", actual)
    }

    @Test
    fun `Operit receiver registration failure prevents request dispatch`() {
        val failure = IllegalStateException("receiver registration failed")
        var sent = false

        val thrown = assertThrows(IllegalStateException::class.java) {
            runBlocking {
                awaitOperitResultAfterReceiverRegistration(
                    waitForResult = { throw failure },
                    sendRequest = { sent = true }
                )
            }
        }

        assertEquals(failure.message, thrown.message)
        assertFalse(sent)
    }

    @Test
    fun `Operit request failure cancels registered result waiter`() {
        val failure = IllegalStateException("send failed")
        val cancelled = CompletableDeferred<Unit>()

        val thrown = assertThrows(IllegalStateException::class.java) {
            runBlocking {
                awaitOperitResultAfterReceiverRegistration(
                    waitForResult = {
                        try {
                            awaitCancellation()
                        } finally {
                            cancelled.complete(Unit)
                        }
                    },
                    sendRequest = { throw failure }
                )
            }
        }

        assertEquals(failure.message, thrown.message)
        assertTrue(cancelled.isCompleted)
    }
}
