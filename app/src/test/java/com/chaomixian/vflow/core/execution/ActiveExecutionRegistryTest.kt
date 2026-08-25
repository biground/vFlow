package com.chaomixian.vflow.core.execution

import kotlinx.coroutines.Job
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

class ActiveExecutionRegistryTest {

    @Test
    fun `register and unregister track jobs by workflow and instance`() {
        val registry = ActiveExecutionRegistry()
        val first = Job()
        val second = Job()

        registry.register("workflow", "first", first)
        registry.register("workflow", "second", second)

        assertTrue(registry.isRunning("workflow"))
        assertEquals(setOf(first, second), registry.jobs("workflow").toSet())

        registry.unregister("workflow", "first")
        assertEquals(listOf(second), registry.jobs("workflow"))
        registry.unregister("workflow", "second")
        assertFalse(registry.isRunning("workflow"))
    }

    @Test
    fun `reads remain safe while instances register and unregister`() {
        val registry = ActiveExecutionRegistry()
        val workerCount = 4
        val iterations = 2_000
        val start = CountDownLatch(1)
        val done = CountDownLatch(workerCount + 1)
        val failure = AtomicReference<Throwable?>()
        val executor = Executors.newFixedThreadPool(workerCount + 1)

        repeat(workerCount) { worker ->
            executor.execute {
                try {
                    start.await()
                    repeat(iterations) { index ->
                        val instanceId = "$worker-$index"
                        registry.register("workflow", instanceId, Job())
                        registry.unregister("workflow", instanceId)
                    }
                } catch (error: Throwable) {
                    failure.compareAndSet(null, error)
                } finally {
                    done.countDown()
                }
            }
        }
        executor.execute {
            try {
                start.await()
                repeat(iterations * workerCount) {
                    registry.isRunning("workflow")
                    registry.jobs("workflow")
                }
            } catch (error: Throwable) {
                failure.compareAndSet(null, error)
            } finally {
                done.countDown()
            }
        }

        start.countDown()
        try {
            assertTrue(done.await(5, TimeUnit.SECONDS))
        } finally {
            executor.shutdownNow()
        }

        assertNull(failure.get())
        assertFalse(registry.isRunning("workflow"))
        assertTrue(registry.jobs("workflow").isEmpty())
    }
}
