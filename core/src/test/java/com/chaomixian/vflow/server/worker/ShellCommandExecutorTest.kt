package com.chaomixian.vflow.server.worker

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

class ShellCommandExecutorTest {

    @Test
    fun `large stderr is drained without blocking command completion`() {
        val streamExecutor = Executors.newFixedThreadPool(2)
        try {
            val result = executeShellCommand(
                """python3 -c 'import signal,sys; signal.alarm(3); sys.stderr.write("x" * 1048576)'""",
                streamExecutor
            )

            assertTrue(result.success)
            assertEquals(0, result.exitCode)
            assertEquals("", result.output)
        } finally {
            streamExecutor.shutdownNow()
            assertTrue(streamExecutor.awaitTermination(1, TimeUnit.SECONDS))
        }
    }
}
