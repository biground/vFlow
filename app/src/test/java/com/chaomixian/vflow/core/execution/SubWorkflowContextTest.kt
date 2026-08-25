package com.chaomixian.vflow.core.execution

import android.content.ContextWrapper
import com.chaomixian.vflow.core.workflow.model.Workflow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.util.Stack

class SubWorkflowContextTest {

    @Test
    fun subWorkflowContextHasIndependentLoopStack() {
        val parentState = LoopState.CountLoopState(totalIterations = 3)
        val parentContext = ExecutionContext(
            applicationContext = ContextWrapper(null),
            variables = mutableMapOf(),
            magicVariables = mutableMapOf(),
            services = ExecutionServices(),
            allSteps = emptyList(),
            currentStepIndex = 0,
            stepOutputs = mutableMapOf(),
            loopStack = Stack<LoopState>().apply { push(parentState) },
            namedVariables = mutableMapOf(),
            workflowStack = Stack<String>().apply { push("parent") },
            workDir = File("build/test-workdir")
        )

        val subContext = createSubWorkflowContext(
            Workflow(id = "child", name = "Child"),
            parentContext
        )

        assertNotSame(parentContext.loopStack, subContext.loopStack)
        assertTrue(subContext.loopStack.isEmpty())

        subContext.loopStack.push(LoopState.ForEachLoopState(emptyList()))
        assertEquals(1, parentContext.loopStack.size)
        assertSame(parentState, parentContext.loopStack.peek())
    }
}
