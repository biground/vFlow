package com.chaomixian.vflow.services

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShellManagerProcessTest {

    @Test
    fun `legacy shell output preserves successful command output`() {
        val result = ShellManager.ShellCommandResult(
            output = "Error from command stdout",
            exitCode = 0,
            success = true
        )

        assertEquals("Error from command stdout", legacyShellCommandOutput(result))
    }

    @Test
    fun `legacy shell output preserves canonical root failure`() {
        val result = ShellManager.ShellCommandResult(
            output = "Error: root command failed",
            exitCode = 1,
            success = false
        )

        assertEquals("Error: root command failed", legacyShellCommandOutput(result))
    }

    @Test
    fun `legacy shell output canonicalizes Shizuku failures`() {
        assertEquals(
            "Error: (code 7): denied",
            legacyShellCommandOutput(
                ShellManager.ShellCommandResult("Error (code 7): denied", 7, false)
            )
        )
        assertEquals(
            "Error: Permission denied: binder rejected the call",
            legacyShellCommandOutput(
                ShellManager.ShellCommandResult(
                    "Permission denied: binder rejected the call",
                    -1,
                    false
                )
            )
        )
        assertEquals(
            "Error: Exception: binder disconnected",
            legacyShellCommandOutput(
                ShellManager.ShellCommandResult("Exception: binder disconnected", -1, false)
            )
        )
    }

    @Test(timeout = 5_000L)
    fun `large stderr is drained without blocking root shell completion`() = runBlocking {
        val result = executeInteractiveShellCommand(
            command = """python3 -c 'import signal,sys; signal.alarm(3); sys.stderr.write("x" * 1048576)'""",
            processFactory = { Runtime.getRuntime().exec(arrayOf("sh")) }
        )

        assertTrue(result.success)
        assertEquals(0, result.exitCode)
        assertEquals("Success", result.output)
    }

    @Test(timeout = 5_000L)
    fun `large stderr is drained from direct shell process`() = runBlocking {
        val result = awaitProcessOutput(
            ProcessBuilder(
                "sh",
                "-c",
                """python3 -c 'import signal,sys; signal.alarm(3); sys.stderr.write("x" * 1048576)'"""
            ).start()
        )

        assertEquals(0, result.exitCode)
        assertEquals("", result.stdout)
        assertEquals(1_048_576, result.stderr.length)
    }
}
