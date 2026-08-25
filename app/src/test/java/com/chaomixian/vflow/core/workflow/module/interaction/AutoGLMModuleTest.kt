package com.chaomixian.vflow.core.workflow.module.interaction

import org.junit.Assert.assertEquals
import org.junit.Test

class AutoGLMModuleTest {

    @Test
    fun `action feedback preserves the tool result`() {
        assertEquals(
            "Failed: 无法执行按键。",
            resolveAutoGlmActionFeedback("Back", "Failed: 无法执行按键。")
        )
    }

    @Test
    fun `action feedback reports when no action was executed`() {
        assertEquals(
            "Failed: Action 'Tap' was not executed.",
            resolveAutoGlmActionFeedback("Tap", null)
        )
    }
}
