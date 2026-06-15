package com.chaomixian.vflow.ui.workflow_editor

import com.chaomixian.vflow.core.workflow.model.ActionStep

internal object TriggerStepEditApplier {
    fun applyEdit(
        currentStep: ActionStep,
        savedStep: ActionStep,
        focusedInputId: String?
    ): ActionStep {
        val parameters = if (focusedInputId != null) {
            currentStep.parameters.toMutableMap().apply {
                putAll(savedStep.parameters)
            }
        } else {
            savedStep.parameters
        }
        return currentStep
            .copy(parameters = parameters)
            .withConstraints(savedStep.constraints)
    }
}
