package com.chaomixian.vflow.core.workflow.module.logic

import android.content.ContextWrapper
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.execution.ExecutionServices
import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.module.ExecutionSignal
import com.chaomixian.vflow.core.module.ModuleRegistry
import com.chaomixian.vflow.core.types.basic.VBoolean
import com.chaomixian.vflow.core.workflow.model.ActionStep
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.util.Stack

class ElseModuleTest {

    @Test
    fun `else reads outer if across a closed loop containing another if`() = runBlocking {
        ModuleRegistry.register(IfModule())
        ModuleRegistry.register(ElseModule())
        ModuleRegistry.register(EndIfModule())
        ModuleRegistry.register(LoopModule())
        ModuleRegistry.register(EndLoopModule())

        val outerIf = ActionStep(IF_START_ID, emptyMap(), id = "outer-if")
        val innerIf = ActionStep(IF_START_ID, emptyMap(), id = "inner-if")
        val steps = listOf(
            outerIf,
            ActionStep(LOOP_START_ID, emptyMap(), id = "loop-start"),
            innerIf,
            ActionStep(IF_END_ID, emptyMap(), id = "inner-end-if"),
            ActionStep(LOOP_END_ID, emptyMap(), id = "loop-end"),
            ActionStep(ELSE_ID, emptyMap(), id = "outer-else"),
            ActionStep(IF_END_ID, emptyMap(), id = "outer-end-if")
        )
        val context = ExecutionContext(
            applicationContext = ContextWrapper(null),
            variables = mutableMapOf(),
            magicVariables = mutableMapOf(),
            services = ExecutionServices(),
            allSteps = steps,
            currentStepIndex = 5,
            stepOutputs = mutableMapOf(
                outerIf.id to mapOf("result" to VBoolean(true)),
                innerIf.id to mapOf("result" to VBoolean(false))
            ),
            loopStack = Stack(),
            namedVariables = mutableMapOf(),
            workDir = File("build/test-workdir")
        )

        val result = ElseModule().execute(context) { }

        assertTrue(result is ExecutionResult.Signal)
        assertEquals(6, ((result as ExecutionResult.Signal).signal as ExecutionSignal.Jump).pc)
    }
}
