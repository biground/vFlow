package com.chaomixian.vflow.core.module

import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ModuleRegistryConcurrencyContractTest {

    @Test
    fun `registry reads wait for a registry rebuild transaction`() {
        val mutationEntered = CountDownLatch(1)
        val releaseMutation = CountDownLatch(1)
        val readerStarted = CountDownLatch(1)
        val readerFinished = CountDownLatch(1)

        val mutationThread = Thread {
            ModuleRegistry.withRegistryMutationLock {
                mutationEntered.countDown()
                releaseMutation.await(5, TimeUnit.SECONDS)
            }
        }
        mutationThread.start()
        assertTrue(mutationEntered.await(2, TimeUnit.SECONDS))

        val readerThread = Thread {
            readerStarted.countDown()
            ModuleRegistry.getModule("missing")
            readerFinished.countDown()
        }
        readerThread.start()
        assertTrue(readerStarted.await(2, TimeUnit.SECONDS))

        try {
            assertFalse(readerFinished.await(100, TimeUnit.MILLISECONDS))
        } finally {
            releaseMutation.countDown()
            mutationThread.join(2_000)
            readerThread.join(2_000)
        }
        assertTrue(readerFinished.await(0, TimeUnit.MILLISECONDS))
    }
}
