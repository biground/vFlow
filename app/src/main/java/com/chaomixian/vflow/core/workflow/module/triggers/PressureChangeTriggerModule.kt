package com.chaomixian.vflow.core.workflow.module.triggers

import android.content.Context
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.module.ActionMetadata
import com.chaomixian.vflow.core.module.BaseModule
import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.module.InputDefinition
import com.chaomixian.vflow.core.module.OutputDefinition
import com.chaomixian.vflow.core.module.ParameterType
import com.chaomixian.vflow.core.module.ProgressUpdate
import com.chaomixian.vflow.core.types.VTypeRegistry
import com.chaomixian.vflow.core.types.basic.VNumber
import com.chaomixian.vflow.core.types.basic.VString
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.ui.workflow_editor.PillUtil

class PressureChangeTriggerModule : BaseModule() {
    companion object {
        const val ID = "vflow.trigger.pressure_change"
        const val DIRECTION_ANY = "any"
        const val DIRECTION_UP = "up"
        const val DIRECTION_DOWN = "down"
        const val INPUT_DIRECTION = "direction"
        const val INPUT_COOLDOWN_SECONDS = "cooldown_seconds"
        const val DEFAULT_COOLDOWN_SECONDS = 30L

        private val DIRECTION_OPTIONS = listOf(DIRECTION_ANY, DIRECTION_UP, DIRECTION_DOWN)
        private val DIRECTION_LEGACY_MAP = mapOf(
            "任意" to DIRECTION_ANY,
            "上升" to DIRECTION_UP,
            "下降" to DIRECTION_DOWN,
            "向上" to DIRECTION_UP,
            "向下" to DIRECTION_DOWN,
            "Any" to DIRECTION_ANY,
            "Up" to DIRECTION_UP,
            "Down" to DIRECTION_DOWN,
        )

        fun normalizeCooldownSeconds(value: Any?): Long {
            return ((value as? Number)?.toLong() ?: DEFAULT_COOLDOWN_SECONDS).coerceAtLeast(0L)
        }
    }

    override val id = ID

    override val metadata = ActionMetadata(
        name = "气压变化触发器",
        nameStringRes = R.string.module_vflow_trigger_pressure_change_name,
        description = "当气压变化超过阈值时触发工作流。",
        descriptionStringRes = R.string.module_vflow_trigger_pressure_change_desc,
        iconRes = R.drawable.rounded_analytics_24,
        category = "触发器",
        categoryId = "trigger"
    )

    override fun getInputs(): List<InputDefinition> = listOf(
        InputDefinition(
            id = INPUT_DIRECTION,
            name = "方向",
            staticType = ParameterType.ENUM,
            defaultValue = DIRECTION_ANY,
            options = DIRECTION_OPTIONS,
            optionsStringRes = listOf(
                R.string.option_vflow_trigger_pressure_direction_any,
                R.string.option_vflow_trigger_pressure_direction_up,
                R.string.option_vflow_trigger_pressure_direction_down,
            ),
            legacyValueMap = DIRECTION_LEGACY_MAP,
            nameStringRes = R.string.param_vflow_trigger_pressure_direction_name
        ),
        InputDefinition(
            id = INPUT_COOLDOWN_SECONDS,
            name = "冷却时间",
            staticType = ParameterType.NUMBER,
            defaultValue = DEFAULT_COOLDOWN_SECONDS.toDouble(),
            nameStringRes = R.string.param_vflow_trigger_pressure_cooldown_name
        )
    )

    override fun getOutputs(step: ActionStep?): List<OutputDefinition> = listOf(
        OutputDefinition(
            id = "direction",
            name = "方向",
            typeName = VTypeRegistry.STRING.id,
            nameStringRes = R.string.output_vflow_trigger_pressure_direction_name
        ),
        OutputDefinition(
            id = "pressure",
            name = "当前气压",
            typeName = VTypeRegistry.NUMBER.id,
            nameStringRes = R.string.output_vflow_trigger_pressure_pressure_name
        ),
        OutputDefinition(
            id = "pressure_delta",
            name = "气压变化",
            typeName = VTypeRegistry.NUMBER.id,
            nameStringRes = R.string.output_vflow_trigger_pressure_delta_name
        )
    )

    override suspend fun execute(
        context: ExecutionContext,
        onProgress: suspend (ProgressUpdate) -> Unit
    ): ExecutionResult {
        onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_trigger_pressure_triggered)))
        val data = context.triggerData as? PressureChangeTriggerData
            ?: PressureChangeTriggerData(DIRECTION_ANY, 0f, 0f)

        return ExecutionResult.Success(
            mapOf(
                "direction" to VString(data.direction),
                "pressure" to VNumber(data.pressure.toDouble()),
                "pressure_delta" to VNumber(data.pressureDelta.toDouble()),
            )
        )
    }

    override fun getSummary(context: Context, step: ActionStep): CharSequence {
        val directionInput = getInputs().first { it.id == INPUT_DIRECTION }
        val rawDirection = step.parameters[INPUT_DIRECTION] as? String ?: DIRECTION_ANY
        val direction = directionInput.normalizeEnumValue(rawDirection) ?: DIRECTION_ANY
        val cooldown = normalizeCooldownSeconds(step.parameters[INPUT_COOLDOWN_SECONDS])
        val directionPill = PillUtil.createPillFromParam(direction, directionInput, isModuleOption = true)
        return PillUtil.buildSpannable(
            context,
            context.getString(R.string.summary_vflow_trigger_pressure_prefix),
            " ",
            directionPill,
            " ",
            context.getString(R.string.summary_vflow_trigger_pressure_cooldown, cooldown)
        )
    }
}
