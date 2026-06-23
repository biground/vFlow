package com.chaomixian.vflow.ui.workflow_editor

import com.chaomixian.vflow.core.workflow.model.ActionStep
import org.junit.Assert.assertEquals
import org.junit.Test

class TriggerConstraintEditApplierTest {
    @Test
    fun applySavedConstraintAppendsNewConstraintToParentList() {
        val existing = listOf(
            ActionStep(
                moduleId = "vflow.constraint.time_range",
                parameters = mapOf("start_time" to "08:00"),
                id = "constraint-1"
            )
        )
        val nestedConstraint = ActionStep(
            moduleId = "vflow.constraint.screen_state",
            parameters = emptyMap(),
            id = "nested"
        )
        val savedStep = ActionStep(
            moduleId = "vflow.constraint.charging_state",
            parameters = mapOf("expected" to "true"),
            id = "constraint-2"
        ).withConstraints(listOf(nestedConstraint))

        val updated = TriggerConstraintEditApplier.applySavedConstraint(
            currentConstraints = existing,
            index = -1,
            savedStep = savedStep
        )

        assertEquals(2, updated.size)
        assertEquals(existing.first(), updated.first())
        assertEquals("vflow.constraint.charging_state", updated[1].moduleId)
        assertEquals(emptyList<ActionStep>(), updated[1].constraints)
    }

    @Test
    fun applySavedConstraintReplacesExistingConstraintAtIndex() {
        val first = ActionStep(
            moduleId = "vflow.constraint.time_range",
            parameters = emptyMap(),
            id = "constraint-1"
        )
        val second = ActionStep(
            moduleId = "vflow.constraint.weekday",
            parameters = mapOf("days" to listOf(1, 2, 3)),
            id = "constraint-2"
        )
        val replacement = ActionStep(
            moduleId = "vflow.constraint.charging_state",
            parameters = mapOf("expected" to "false"),
            id = "constraint-3"
        )

        val updated = TriggerConstraintEditApplier.applySavedConstraint(
            currentConstraints = listOf(first, second),
            index = 1,
            savedStep = replacement
        )

        assertEquals(listOf(first, replacement), updated)
    }
}
