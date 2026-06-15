package com.chaomixian.vflow.ui.workflow_editor

import com.chaomixian.vflow.core.workflow.model.ActionStep
import org.junit.Assert.assertEquals
import org.junit.Test

class TriggerStepEditApplierTest {
    @Test
    fun applyExistingTriggerEditPreservesSavedConstraints() {
        val existingStep = ActionStep(
            moduleId = "vflow.trigger.location",
            parameters = mapOf("event" to "enter"),
            id = "trigger-1"
        )
        val constraint = ActionStep(
            moduleId = "vflow.constraint.time_range",
            parameters = mapOf("start_time" to "00:00", "end_time" to "12:00"),
            id = "constraint-1"
        )
        val savedStep = ActionStep(
            moduleId = "vflow.trigger.location",
            parameters = mapOf("event" to "exit"),
            id = "trigger-1"
        ).withConstraints(listOf(constraint))

        val editedStep = TriggerStepEditApplier.applyEdit(
            currentStep = existingStep,
            savedStep = savedStep,
            focusedInputId = null
        )

        assertEquals(mapOf("event" to "exit"), editedStep.parameters)
        assertEquals(listOf(constraint), editedStep.constraints)
    }

    @Test
    fun applyFocusedTriggerEditMergesParametersAndPreservesSavedConstraints() {
        val existingStep = ActionStep(
            moduleId = "vflow.trigger.location",
            parameters = mapOf("event" to "enter", "radius" to 100),
            id = "trigger-1"
        )
        val constraint = ActionStep(
            moduleId = "vflow.constraint.weekday",
            parameters = mapOf("days" to listOf(1, 2, 3)),
            id = "constraint-1"
        )
        val savedStep = ActionStep(
            moduleId = "vflow.trigger.location",
            parameters = mapOf("radius" to 200),
            id = "trigger-1"
        ).withConstraints(listOf(constraint))

        val editedStep = TriggerStepEditApplier.applyEdit(
            currentStep = existingStep,
            savedStep = savedStep,
            focusedInputId = "radius"
        )

        assertEquals(mapOf("event" to "enter", "radius" to 200), editedStep.parameters)
        assertEquals(listOf(constraint), editedStep.constraints)
    }
}
