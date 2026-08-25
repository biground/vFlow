package com.chaomixian.vflow.core.workflow.module.interaction

import org.junit.Assert.assertEquals
import org.junit.Test

class AgentToolsTest {

    @Test
    fun `successful global action keeps existing feedback`() {
        assertEquals("Success: 执行了按键。", agentGlobalActionResult(true))
    }

    @Test
    fun `rejected global action returns failure feedback`() {
        assertEquals("Failed: 无法执行按键。", agentGlobalActionResult(false))
    }

    @Test
    fun `quoted shell argument preserves metacharacters literally`() {
        val payload = "alpha ' \" \$(printf injected) `printf backtick`; \\line\nsecond \$HOME"
        val process = ProcessBuilder(
            "sh",
            "-c",
            "printf '%s' ${quoteAgentShellArgument(payload)}"
        ).start()

        val stdout = process.inputStream.bufferedReader().use { it.readText() }
        val stderr = process.errorStream.bufferedReader().use { it.readText() }

        assertEquals(0, process.waitFor())
        assertEquals("", stderr)
        assertEquals(payload, stdout)
    }
}
