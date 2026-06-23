package com.chaomixian.vflow.core.execution

import android.content.ContextWrapper
import com.chaomixian.vflow.core.module.ActionMetadata
import com.chaomixian.vflow.core.module.BaseModule
import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.module.ModuleRegistry
import com.chaomixian.vflow.core.module.OutputDefinition
import com.chaomixian.vflow.core.module.ProgressUpdate
import com.chaomixian.vflow.core.types.VTypeRegistry
import com.chaomixian.vflow.core.types.basic.VNull
import com.chaomixian.vflow.core.types.basic.VString
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.core.workflow.model.Workflow
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test
import java.io.File
import java.util.Stack

class WorkflowExecutorTriggerSeedTest {

    @After
    fun tearDown() {
        ModuleRegistry.reset()
    }

    @Test
    fun `seedTriggerOutputs fills missing declared trigger outputs with null objects`() = runBlocking {
        val triggerModuleId = "test.trigger.partial"
        val triggerStep = ActionStep(
            id = "trigger-1",
            moduleId = triggerModuleId,
            parameters = emptyMap()
        )
        val workflow = Workflow(
            id = "workflow-1",
            name = "测试",
            triggers = listOf(triggerStep),
            steps = emptyList()
        )
        val context = ExecutionContext(
            applicationContext = ContextWrapper(null),
            variables = mutableMapOf(),
            magicVariables = mutableMapOf(),
            services = ExecutionServices(),
            allSteps = workflow.steps,
            currentStepIndex = -1,
            stepOutputs = mutableMapOf(),
            loopStack = Stack(),
            namedVariables = mutableMapOf(),
            workDir = File("build/test-workdir")
        )
        ModuleRegistry.register(PartialTriggerModule(triggerModuleId))

        WorkflowExecutor.seedTriggerOutputs(workflow, context, triggerStep.id)

        val outputs = context.stepOutputs.getValue(triggerStep.id)
        assertEquals("ChinaNet-888_5G", outputs.getValue("ssid").asString())
        assertSame(VNull, outputs["signal_level"])
    }

    private class PartialTriggerModule(
        override val id: String
    ) : BaseModule() {
        override val metadata = ActionMetadata(
            name = "Partial trigger",
            description = "",
            iconRes = 0,
            category = "trigger"
        )

        override fun getOutputs(step: ActionStep?): List<OutputDefinition> = listOf(
            OutputDefinition("ssid", "SSID", VTypeRegistry.STRING.id),
            OutputDefinition("signal_level", "Signal level", VTypeRegistry.NUMBER.id)
        )

        override suspend fun execute(
            context: ExecutionContext,
            onProgress: suspend (ProgressUpdate) -> Unit
        ): ExecutionResult {
            return ExecutionResult.Success(
                outputs = mapOf("ssid" to VString("ChinaNet-888_5G"))
            )
        }
    }
}
