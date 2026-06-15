package com.chaomixian.vflow.ui.workflow_editor

import com.chaomixian.vflow.core.workflow.model.ActionStep

internal object TriggerConstraintEditApplier {
    fun applySavedConstraint(
        currentConstraints: List<ActionStep>,
        index: Int,
        savedStep: ActionStep
    ): List<ActionStep> {
        val normalizedStep = savedStep.withConstraints(emptyList())
        return if (index in currentConstraints.indices) {
            currentConstraints.toMutableList().apply {
                this[index] = normalizedStep
            }
        } else {
            currentConstraints + normalizedStep
        }
    }
}
