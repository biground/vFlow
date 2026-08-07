package com.chaomixian.vflow.core.execution

import com.chaomixian.vflow.core.module.ExecutionResult
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test

class SubWorkflowFailurePropagationTest {

    @Test
    fun subWorkflowFailureIsPropagatedUnchanged() {
        val failure = ExecutionResult.Failure("子步骤失败", "原始错误")

        val thrown = assertThrows(SubWorkflowExecutionException::class.java) {
            propagateSubWorkflowFailure(failure, propagateToCaller = true)
        }

        assertSame(failure, thrown.failure)
    }

    @Test
    fun rootWorkflowFailureStaysInRootReportingPath() {
        val failure = ExecutionResult.Failure("根步骤失败", "原始错误")

        propagateSubWorkflowFailure(failure, propagateToCaller = false)
    }
}
