package com.chaomixian.vflow.core.execution

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WorkflowExecutionTerminalOutcomeTest {

    @Test
    fun `normal completion is finished`() {
        assertTrue(
            shouldReportExecutionFinished(
                timedOut = false,
                coroutineCancelled = false,
                failureAlreadyReported = false,
                unhandledException = false
            )
        )
    }

    @Test
    fun `reported step failure is not completed again`() {
        assertFalse(
            shouldReportExecutionFinished(
                timedOut = false,
                coroutineCancelled = false,
                failureAlreadyReported = true,
                unhandledException = false
            )
        )
    }

    @Test
    fun `timeout cancellation and unhandled exception are cancelled`() {
        listOf(
            shouldReportExecutionFinished(
                timedOut = true,
                coroutineCancelled = false,
                failureAlreadyReported = false,
                unhandledException = false
            ),
            shouldReportExecutionFinished(
                timedOut = false,
                coroutineCancelled = true,
                failureAlreadyReported = false,
                unhandledException = false
            ),
            shouldReportExecutionFinished(
                timedOut = false,
                coroutineCancelled = false,
                failureAlreadyReported = false,
                unhandledException = true
            )
        ).forEach(::assertFalse)
    }
}
