package com.chaomixian.vflow.core.logging

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WorkflowDiagnosticLogFormatterTest {

    @Test
    fun `format key values keeps labels and escapes newlines`() {
        val formatted = WorkflowDiagnosticLogFormatter.formatKeyValues(
            mapOf(
                "workflow" to "下班打卡",
                "content" to "第一行\n第二行",
                "allowed" to true
            )
        )

        assertTrue(formatted.contains("workflow=下班打卡"))
        assertTrue(formatted.contains("content=第一行\\n第二行"))
        assertTrue(formatted.contains("allowed=true"))
    }

    @Test
    fun `format value truncates long content`() {
        val formatted = WorkflowDiagnosticLogFormatter.formatValue("x".repeat(300))

        assertTrue(formatted.contains("truncated"))
        assertTrue(formatted.length < 280)
    }
}
