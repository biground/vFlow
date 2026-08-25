package com.chaomixian.vflow.core.workflow.module.integration

import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.types.basic.VString
import com.chaomixian.vflow.services.ShellManager
import org.junit.Assert.assertEquals
import org.junit.Test

class BaseAppShortcutModuleTest {

    @Test
    fun `shizuku command failure becomes module failure regardless of output prefix`() {
        val shellResult = ShellManager.ShellCommandResult(
            output = "Error (code 1): Activity not started",
            exitCode = 1,
            success = false
        )

        assertEquals(
            ExecutionResult.Failure("Execution failed", shellResult.output),
            mapAppShortcutCommandResult(shellResult, "Execution failed")
        )
    }

    @Test
    fun `root command failure remains module failure`() {
        val shellResult = ShellManager.ShellCommandResult(
            output = "Error: permission denied",
            exitCode = 1,
            success = false
        )

        assertEquals(
            ExecutionResult.Failure("Execution failed", shellResult.output),
            mapAppShortcutCommandResult(shellResult, "Execution failed")
        )
    }

    @Test
    fun `successful command preserves output`() {
        val shellResult = ShellManager.ShellCommandResult(
            output = "Starting: Intent",
            exitCode = 0,
            success = true
        )

        assertEquals(
            ExecutionResult.Success(mapOf("result" to VString(shellResult.output))),
            mapAppShortcutCommandResult(shellResult, "Execution failed")
        )
    }
}
