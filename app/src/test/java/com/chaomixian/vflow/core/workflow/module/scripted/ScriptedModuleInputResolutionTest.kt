package com.chaomixian.vflow.core.workflow.module.scripted

import android.content.ContextWrapper
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.execution.ExecutionServices
import com.chaomixian.vflow.core.types.basic.VString
import java.io.File
import java.util.Stack
import org.junit.Assert.assertEquals
import org.junit.Test

class ScriptedModuleInputResolutionTest {

    @Test
    fun `enabled magic variable uses the resolved value`() {
        val context = inputContext(raw = "{{source.value}}", resolved = "resolved")
        val input = JsonInput("value", "值", "string", acceptsMagicVariable = true)
            .toInputDefinition()

        assertEquals("resolved", resolveScriptedModuleInput(input, context))
    }

    @Test
    fun `disabled magic variable keeps the raw value`() {
        val context = inputContext(raw = "{{source.value}}", resolved = "resolved")
        val input = JsonInput("value", "值", "string", acceptsMagicVariable = false)
            .toInputDefinition()

        assertEquals("{{source.value}}", resolveScriptedModuleInput(input, context))
    }

    private fun inputContext(raw: String, resolved: String) = ExecutionContext(
        applicationContext = ContextWrapper(null),
        variables = mutableMapOf("value" to VString(raw)),
        magicVariables = mutableMapOf("value" to VString(resolved)),
        services = ExecutionServices(),
        allSteps = emptyList(),
        currentStepIndex = 0,
        stepOutputs = mutableMapOf(),
        loopStack = Stack(),
        namedVariables = mutableMapOf(),
        workDir = File("build/test-workdir")
    )
}
