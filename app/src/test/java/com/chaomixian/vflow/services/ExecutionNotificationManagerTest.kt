package com.chaomixian.vflow.services

import com.chaomixian.vflow.core.logging.DebugLogger
import com.chaomixian.vflow.core.workflow.model.Workflow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class ExecutionNotificationManagerTest {

    @Test
    fun `updateState before initialize is ignored instead of crashing`() {
        val workflow = testWorkflow()

        try {
            ExecutionNotificationManager.updateState(
                workflow,
                ExecutionNotificationState.Running(progress = 0, message = "正在开始...")
            )
        } catch (e: UninitializedPropertyAccessException) {
            fail("updateState should tolerate cold-start execution before notification initialization")
        }
    }

    @Test
    fun `updateState before initialize records why notification was skipped`() {
        val logCount = DebugLogger.getRecentLogsForCrash().size

        ExecutionNotificationManager.updateState(
            testWorkflow(),
            ExecutionNotificationState.Running(progress = 0, message = "正在开始...")
        )

        val logs = DebugLogger.getRecentLogsForCrash()
        assertEquals(logCount + 1, logs.size)
        assertTrue(
            logs.last().let {
                it.contains("notification-update-skipped") &&
                    it.contains("workflowId=workflow-1") &&
                    it.contains("reason=manager-not-initialized")
            }
        )
    }

    @Test
    fun `cancelNotification before initialize is ignored instead of crashing`() {
        try {
            ExecutionNotificationManager.cancelNotification()
        } catch (e: UninitializedPropertyAccessException) {
            fail("cancelNotification should tolerate cold-start execution before notification initialization")
        }
    }

    @Test
    fun `cancelNotification before initialize records why cancellation was skipped`() {
        val logCount = DebugLogger.getRecentLogsForCrash().size

        ExecutionNotificationManager.cancelNotification()

        val logs = DebugLogger.getRecentLogsForCrash()
        assertEquals(logCount + 1, logs.size)
        assertTrue(
            logs.last().let {
                it.contains("notification-cancel-skipped") &&
                    it.contains("reason=manager-not-initialized")
            }
        )
    }

    private fun testWorkflow() = Workflow(
        id = "workflow-1",
        name = "测试工作流"
    )
}
