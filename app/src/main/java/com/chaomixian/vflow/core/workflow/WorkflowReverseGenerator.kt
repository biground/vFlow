package com.chaomixian.vflow.core.workflow

import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.core.workflow.model.Workflow
import java.util.UUID

object WorkflowReverseGenerator {
    private const val APP_START_TRIGGER_ID = "vflow.trigger.app_start"
    private const val APP_EVENT_OPENED = "opened"
    private const val APP_EVENT_CLOSED = "closed"

    private const val ACTION_ON = "on"
    private const val ACTION_OFF = "off"
    private const val STATE_ON = "on"
    private const val STATE_OFF = "off"
    private const val MODE_DARK = "dark"
    private const val MODE_LIGHT = "light"

    private val actionStateModuleIds = setOf(
        "vflow.system.vibration_mode",
        "vflow.system.do_not_disturb"
    )

    private val stateModuleIds = setOf(
        "vflow.system.wifi",
        "vflow.system.bluetooth"
    )

    fun generate(source: Workflow): Workflow {
        val reversed = source.copy(
            id = UUID.randomUUID().toString(),
            name = buildReverseName(source.name),
            triggers = source.triggers.map(::reverseStep),
            steps = source.steps.map(::reverseStep),
            isEnabled = false,
            isFavorite = false,
            wasEnabledBeforePermissionsLost = false,
            shortcutName = null,
            modifiedAt = System.currentTimeMillis()
        ).withTriggerConstraints(source.triggerConstraints.map(::cloneStep))

        return reversed
    }

    private fun buildReverseName(sourceName: String): String {
        return if (sourceName.endsWith("（反向）")) {
            sourceName
        } else {
            "$sourceName（反向）"
        }
    }

    private fun reverseStep(step: ActionStep): ActionStep {
        val reversedParameters = when (step.moduleId) {
            APP_START_TRIGGER_ID -> step.parameters.withReversedStringValue(
                key = "event",
                first = APP_EVENT_OPENED,
                second = APP_EVENT_CLOSED
            )
            in actionStateModuleIds -> step.parameters.withReversedStringValue(
                key = "action",
                first = ACTION_ON,
                second = ACTION_OFF
            )
            in stateModuleIds -> step.parameters.withReversedStringValue(
                key = "state",
                first = STATE_ON,
                second = STATE_OFF
            )
            "vflow.system.darkmode" -> step.parameters.withReversedStringValue(
                key = "mode",
                first = MODE_DARK,
                second = MODE_LIGHT
            )
            else -> cloneParameters(step.parameters)
        }

        return step.copy(
            parameters = reversedParameters,
            id = UUID.randomUUID().toString()
        ).withConstraints(step.constraints.map(::cloneStep))
    }

    private fun cloneStep(step: ActionStep): ActionStep {
        return step.copy(
            parameters = cloneParameters(step.parameters),
            id = UUID.randomUUID().toString()
        ).withConstraints(step.constraints.map(::cloneStep))
    }

    private fun Map<String, Any?>.withReversedStringValue(
        key: String,
        first: String,
        second: String
    ): Map<String, Any?> {
        return cloneParameters(this).toMutableMap().apply {
            this[key] = when (this[key] as? String) {
                first -> second
                second -> first
                else -> this[key]
            }
        }
    }

    private fun cloneParameters(parameters: Map<String, Any?>): Map<String, Any?> {
        return parameters.entries.associate { (key, value) ->
            key to cloneValue(value)
        }
    }

    private fun cloneValue(value: Any?): Any? {
        return when (value) {
            is Map<*, *> -> value.entries.associate { (key, nestedValue) ->
                key.toString() to cloneValue(nestedValue)
            }
            is List<*> -> value.map(::cloneValue)
            else -> value
        }
    }
}
