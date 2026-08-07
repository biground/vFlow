package com.chaomixian.vflow.core.execution

import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

class ExecutionLogStoreTest {

    @Test
    fun `execution instances keep independent logs and cleanup`() {
        val logs = ExecutionLogStore()

        logs.start("same-workflow_a", "header-a\n")
        logs.start("same-workflow_b", "header-b\n")
        logs.append("same-workflow_a", "entry-a\n")
        logs.append("same-workflow_b", "entry-b\n")
        logs.remove("same-workflow_a")

        assertEquals("", logs.snapshot("same-workflow_a"))
        assertEquals("header-b\nentry-b\n", logs.snapshot("same-workflow_b"))
    }

    @Test
    fun `concurrent appends preserve every complete entry`() {
        val logs = ExecutionLogStore()
        val threadCount = 4
        val entriesPerThread = 1_000
        val start = CountDownLatch(1)
        val done = CountDownLatch(threadCount)
        val executor = Executors.newFixedThreadPool(threadCount)
        logs.start("instance", "")

        repeat(threadCount) {
            executor.execute {
                start.await()
                repeat(entriesPerThread) {
                    logs.append("instance", "x")
                }
                done.countDown()
            }
        }

        start.countDown()
        try {
            check(done.await(5, TimeUnit.SECONDS)) { "concurrent appends timed out" }
        } finally {
            executor.shutdownNow()
        }

        assertEquals(threadCount * entriesPerThread, logs.snapshot("instance").length)
    }
}
