package com.chaomixian.vflow.core.workflow

import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.core.workflow.model.Workflow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Test

class WorkflowReverseGeneratorTest {

    @Test
    fun `generate keeps unknown steps while reversing supported trigger and action`() {
        val trigger = ActionStep(
            moduleId = "vflow.trigger.app_start",
            parameters = mapOf(
                "event" to "opened",
                "packageNames" to listOf("com.example.app")
            ),
            id = "trigger-1"
        )
        val reversibleStep = ActionStep(
            moduleId = "vflow.system.vibration_mode",
            parameters = mapOf("action" to "off"),
            id = "step-1"
        )
        val unknownStep = ActionStep(
            moduleId = "vflow.custom.unknown",
            parameters = mapOf("value" to "unchanged"),
            id = "step-2"
        )
        val workflow = Workflow(
            id = "workflow-1",
            name = "会议静音",
            triggers = listOf(trigger),
            steps = listOf(reversibleStep, unknownStep),
            isEnabled = true,
            folderId = "folder-1"
        )

        val reversed = WorkflowReverseGenerator.generate(workflow)

        assertNotEquals(workflow.id, reversed.id)
        assertEquals("会议静音（反向）", reversed.name)
        assertFalse(reversed.isEnabled)
        assertEquals("folder-1", reversed.folderId)
        assertEquals("closed", reversed.triggers.single().parameters["event"])
        assertEquals(listOf("com.example.app"), reversed.triggers.single().parameters["packageNames"])
        assertEquals("on", reversed.steps[0].parameters["action"])
        assertEquals("vflow.custom.unknown", reversed.steps[1].moduleId)
        assertEquals(mapOf("value" to "unchanged"), reversed.steps[1].parameters)
        assertNotEquals(trigger.id, reversed.triggers.single().id)
        assertNotEquals(reversibleStep.id, reversed.steps[0].id)
        assertNotEquals(unknownStep.id, reversed.steps[1].id)
    }

    @Test
    fun `generate preserves toggle action because it has no stable opposite`() {
        val workflow = Workflow(
            id = "workflow-1",
            name = "振动切换",
            steps = listOf(
                ActionStep(
                    moduleId = "vflow.system.vibration_mode",
                    parameters = mapOf("action" to "toggle"),
                    id = "step-1"
                )
            )
        )

        val reversed = WorkflowReverseGenerator.generate(workflow)

        assertEquals("toggle", reversed.steps.single().parameters["action"])
    }
}
