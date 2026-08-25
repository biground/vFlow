package com.chaomixian.vflow.server.worker

import java.util.concurrent.ExecutorService

internal data class ShellExecResult(
    val output: String,
    val exitCode: Int,
    val success: Boolean
)

internal fun executeShellCommand(command: String, streamExecutor: ExecutorService): ShellExecResult {
    return try {
        val process = Runtime.getRuntime().exec(arrayOf("sh", "-c", command))
        val stdout = streamExecutor.submit<String> {
            process.inputStream.bufferedReader().use { it.readText() }
        }
        val stderr = streamExecutor.submit<String> {
            process.errorStream.bufferedReader().use { it.readText() }
        }
        val exitCode = process.waitFor()
        val stdoutText = stdout.get()
        val stderrText = stderr.get()

        if (exitCode == 0) {
            ShellExecResult(stdoutText.trim(), exitCode, true)
        } else {
            val error = stderrText.ifBlank { stdoutText.ifBlank { "Exit code $exitCode" } }
            ShellExecResult("Error: ${error.trim()}", exitCode, false)
        }
    } catch (e: Exception) {
        ShellExecResult("Error: ${e.message}", -1, false)
    }
}
