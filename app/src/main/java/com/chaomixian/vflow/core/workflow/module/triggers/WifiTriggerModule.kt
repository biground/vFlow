// 文件: main/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiTriggerModule.kt
// 描述: 增加了触发类型，现在支持 Wi-Fi 开启/关闭状态触发 和 网络连接/断开触发。
package com.chaomixian.vflow.core.workflow.module.triggers

import android.content.Context
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.module.*
import com.chaomixian.vflow.core.types.VTypeRegistry
import com.chaomixian.vflow.core.types.basic.VBoolean
import com.chaomixian.vflow.core.types.basic.VDictionary
import com.chaomixian.vflow.core.types.basic.VNumber
import com.chaomixian.vflow.core.types.basic.VString
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.core.workflow.module.triggers.handlers.WifiTriggerHandler
import com.chaomixian.vflow.permissions.PermissionManager
import com.chaomixian.vflow.ui.workflow_editor.PillUtil

class WifiTriggerModule : BaseModule() {
    companion object {
        const val TRIGGER_TYPE_CONNECTION = "connection"
        const val TRIGGER_TYPE_STATE = "state"
        const val TRIGGER_TYPE_SIGNAL = "signal"
        const val CONNECTION_EVENT_CONNECTED = "connected"
        const val CONNECTION_EVENT_DISCONNECTED = "disconnected"
        const val STATE_EVENT_ON = "on"
        const val STATE_EVENT_OFF = "off"
        const val SIGNAL_MODE_PASSIVE = "passive"
        const val SIGNAL_MODE_PRECISE = "precise"
        const val DEFAULT_SIGNAL_COOLDOWN_SECONDS = 60.0
        const val DEFAULT_PRECISE_SCAN_INTERVAL_MINUTES = 15.0
        val SIGNAL_CONDITION_ANY_CHANGE = WifiSignalTriggerEvaluator.CONDITION_ANY_CHANGE
        val SIGNAL_CONDITION_LEVEL_AT_LEAST = WifiSignalTriggerEvaluator.CONDITION_LEVEL_AT_LEAST
        val SIGNAL_CONDITION_LEVEL_AT_MOST = WifiSignalTriggerEvaluator.CONDITION_LEVEL_AT_MOST
        val SIGNAL_CONDITION_BECAME_VISIBLE = WifiSignalTriggerEvaluator.CONDITION_BECAME_VISIBLE
        val SIGNAL_CONDITION_BECAME_INVISIBLE = WifiSignalTriggerEvaluator.CONDITION_BECAME_INVISIBLE
        private val TRIGGER_TYPE_LEGACY_MAP = mapOf(
            "网络连接" to TRIGGER_TYPE_CONNECTION,
            "Wi-Fi状态" to TRIGGER_TYPE_STATE,
            "信号变化" to TRIGGER_TYPE_SIGNAL
        )
        private val CONNECTION_EVENT_LEGACY_MAP = mapOf(
            "连接到" to CONNECTION_EVENT_CONNECTED,
            "断开连接" to CONNECTION_EVENT_DISCONNECTED
        )
        private val STATE_EVENT_LEGACY_MAP = mapOf(
            "开启时" to STATE_EVENT_ON,
            "关闭时" to STATE_EVENT_OFF
        )
    }
    override val id = "vflow.trigger.wifi"
    override val metadata = ActionMetadata(
        nameStringRes = R.string.module_vflow_trigger_wifi_name,
        descriptionStringRes = R.string.module_vflow_trigger_wifi_desc,
        name = "Wi-Fi触发器",  // Fallback
        description = "当Wi-Fi状态或网络连接变化时触发工作流",  // Fallback
        iconRes = R.drawable.rounded_android_wifi_3_bar_24,
        category = "触发器",
        categoryId = "trigger"
    )

    override val requiredPermissions = listOf(PermissionManager.LOCATION, PermissionManager.NEARBY_WIFI)
    override val uiProvider: ModuleUIProvider = WifiTriggerUIProvider()

    private val triggerTypeOptions by lazy { listOf(TRIGGER_TYPE_CONNECTION, TRIGGER_TYPE_STATE, TRIGGER_TYPE_SIGNAL) }
    private val connectionEventOptions by lazy { listOf(CONNECTION_EVENT_CONNECTED, CONNECTION_EVENT_DISCONNECTED) }
    private val stateEventOptions by lazy { listOf(STATE_EVENT_ON, STATE_EVENT_OFF) }
    private val signalModeOptions by lazy { listOf(SIGNAL_MODE_PASSIVE, SIGNAL_MODE_PRECISE) }
    private val signalConditionOptions by lazy {
        listOf(
            SIGNAL_CONDITION_ANY_CHANGE,
            SIGNAL_CONDITION_LEVEL_AT_LEAST,
            SIGNAL_CONDITION_LEVEL_AT_MOST,
            SIGNAL_CONDITION_BECAME_VISIBLE,
            SIGNAL_CONDITION_BECAME_INVISIBLE
        )
    }

    override fun getInputs(): List<InputDefinition> = listOf(
        InputDefinition(
            "trigger_type",
            "触发类型",
            ParameterType.ENUM,
            TRIGGER_TYPE_CONNECTION,
            options = triggerTypeOptions,
            optionsStringRes = listOf(
                R.string.option_vflow_trigger_wifi_type_connection,
                R.string.option_vflow_trigger_wifi_type_state,
                R.string.option_vflow_trigger_wifi_type_signal
            ),
            legacyValueMap = TRIGGER_TYPE_LEGACY_MAP,
            nameStringRes = R.string.param_vflow_trigger_wifi_trigger_type_name
        ),
        // 网络连接
        InputDefinition(
            "connection_event",
            "事件",
            ParameterType.ENUM,
            CONNECTION_EVENT_CONNECTED,
            options = connectionEventOptions,
            optionsStringRes = listOf(
                R.string.option_vflow_trigger_wifi_connection_connected,
                R.string.option_vflow_trigger_wifi_connection_disconnected
            ),
            legacyValueMap = CONNECTION_EVENT_LEGACY_MAP,
            nameStringRes = R.string.param_vflow_trigger_wifi_connection_event_name
        ),
        InputDefinition("network_target", "网络", ParameterType.STRING, defaultValue = WifiTriggerHandler.ANY_WIFI_TARGET, isHidden = true, nameStringRes = R.string.param_vflow_trigger_wifi_network_target_name),
        // Wi-Fi状态
        InputDefinition(
            "state_event",
            "事件",
            ParameterType.ENUM,
            STATE_EVENT_ON,
            options = stateEventOptions,
            optionsStringRes = listOf(
                R.string.option_vflow_trigger_wifi_state_on,
                R.string.option_vflow_trigger_wifi_state_off
            ),
            legacyValueMap = STATE_EVENT_LEGACY_MAP,
            nameStringRes = R.string.param_vflow_trigger_wifi_state_event_name
        ),
        InputDefinition("signal_ssid", "SSID", ParameterType.STRING, defaultValue = "", nameStringRes = R.string.param_vflow_trigger_wifi_signal_ssid_name),
        InputDefinition(
            "signal_mode",
            "监控模式",
            ParameterType.ENUM,
            SIGNAL_MODE_PASSIVE,
            options = signalModeOptions,
            optionsStringRes = listOf(
                R.string.option_vflow_trigger_wifi_signal_mode_passive,
                R.string.option_vflow_trigger_wifi_signal_mode_precise
            ),
            nameStringRes = R.string.param_vflow_trigger_wifi_signal_mode_name
        ),
        InputDefinition(
            "signal_condition",
            "触发条件",
            ParameterType.ENUM,
            SIGNAL_CONDITION_ANY_CHANGE,
            options = signalConditionOptions,
            optionsStringRes = listOf(
                R.string.option_vflow_trigger_wifi_signal_condition_any_change,
                R.string.option_vflow_trigger_wifi_signal_condition_level_at_least,
                R.string.option_vflow_trigger_wifi_signal_condition_level_at_most,
                R.string.option_vflow_trigger_wifi_signal_condition_became_visible,
                R.string.option_vflow_trigger_wifi_signal_condition_became_invisible
            ),
            nameStringRes = R.string.param_vflow_trigger_wifi_signal_condition_name
        ),
        InputDefinition("signal_level_threshold", "信号档位", ParameterType.NUMBER, 2.0, nameStringRes = R.string.param_vflow_trigger_wifi_signal_level_threshold_name),
        InputDefinition("signal_cooldown_seconds", "冷却时间(秒)", ParameterType.NUMBER, DEFAULT_SIGNAL_COOLDOWN_SECONDS, nameStringRes = R.string.param_vflow_trigger_wifi_signal_cooldown_seconds_name),
        InputDefinition("precise_scan_interval_minutes", "精确扫描间隔(分钟)", ParameterType.NUMBER, DEFAULT_PRECISE_SCAN_INTERVAL_MINUTES, nameStringRes = R.string.param_vflow_trigger_wifi_precise_scan_interval_minutes_name)
    )

    override fun getDynamicInputs(step: ActionStep?, allSteps: List<ActionStep>?): List<InputDefinition> {
        val all = getInputs()
        val triggerTypeInput = all.first { it.id == "trigger_type" }
        val rawTriggerType = step?.parameters?.get("trigger_type") as? String ?: TRIGGER_TYPE_CONNECTION
        val triggerType = triggerTypeInput.normalizeEnumValue(rawTriggerType) ?: rawTriggerType
        val dynamicInputs = mutableListOf(all.first { it.id == "trigger_type" })

        when (triggerType) {
            TRIGGER_TYPE_CONNECTION -> {
                dynamicInputs.add(all.first { it.id == "connection_event" })
                dynamicInputs.add(all.first { it.id == "network_target" })
            }
            TRIGGER_TYPE_SIGNAL -> {
                dynamicInputs.add(all.first { it.id == "signal_ssid" })
                dynamicInputs.add(all.first { it.id == "signal_mode" })
                dynamicInputs.add(all.first { it.id == "signal_condition" })
                dynamicInputs.add(all.first { it.id == "signal_level_threshold" })
                dynamicInputs.add(all.first { it.id == "signal_cooldown_seconds" })
                dynamicInputs.add(all.first { it.id == "precise_scan_interval_minutes" })
            }
            else -> {
                dynamicInputs.add(all.first { it.id == "state_event" })
            }
        }
        return dynamicInputs
    }


    override fun getOutputs(step: ActionStep?): List<OutputDefinition> = listOf(
        OutputDefinition("ssid", "网络SSID", VTypeRegistry.STRING.id, nameStringRes = R.string.output_vflow_trigger_wifi_ssid_name),
        OutputDefinition("bssid", "网络BSSID", VTypeRegistry.STRING.id, nameStringRes = R.string.output_vflow_trigger_wifi_bssid_name),
        OutputDefinition("rssi", "RSSI", VTypeRegistry.NUMBER.id, nameStringRes = R.string.output_vflow_trigger_wifi_rssi_name),
        OutputDefinition("signal_level", "信号档位", VTypeRegistry.NUMBER.id, nameStringRes = R.string.output_vflow_trigger_wifi_signal_level_name),
        OutputDefinition("previous_signal_level", "上次信号档位", VTypeRegistry.NUMBER.id, nameStringRes = R.string.output_vflow_trigger_wifi_previous_signal_level_name),
        OutputDefinition("is_visible", "是否可见", VTypeRegistry.BOOLEAN.id, nameStringRes = R.string.output_vflow_trigger_wifi_is_visible_name),
        OutputDefinition("previous_is_visible", "上次是否可见", VTypeRegistry.BOOLEAN.id, nameStringRes = R.string.output_vflow_trigger_wifi_previous_is_visible_name),
        OutputDefinition("scan_mode", "扫描模式", VTypeRegistry.STRING.id, nameStringRes = R.string.output_vflow_trigger_wifi_scan_mode_name),
        OutputDefinition("scan_source", "扫描来源", VTypeRegistry.STRING.id, nameStringRes = R.string.output_vflow_trigger_wifi_scan_source_name)
    )

    override fun getSummary(context: Context, step: ActionStep): CharSequence {
        val allInputs = getInputs()
        val triggerTypeInput = allInputs.first { it.id == "trigger_type" }
        val rawTriggerType = step.parameters["trigger_type"] as? String ?: TRIGGER_TYPE_CONNECTION
        val triggerType = triggerTypeInput.normalizeEnumValue(rawTriggerType) ?: rawTriggerType
        val anyWifi = context.getString(R.string.summary_vflow_trigger_wifi_any_wifi)
        val connectionPrefix = context.getString(R.string.summary_vflow_trigger_wifi_connection_prefix)
        val statePrefix = context.getString(R.string.summary_vflow_trigger_wifi_state_prefix)

        return when (triggerType) {
            TRIGGER_TYPE_CONNECTION -> {
                val rawEvent = step.parameters["connection_event"] as? String ?: CONNECTION_EVENT_CONNECTED
                val target = step.parameters["network_target"] as? String ?: WifiTriggerHandler.ANY_WIFI_TARGET
                val eventPill = PillUtil.createPillFromParam(rawEvent, allInputs.find { it.id == "connection_event" }, isModuleOption = true)
                val targetDescription = if (target == WifiTriggerHandler.ANY_WIFI_TARGET) anyWifi else target
                val targetPill = PillUtil.Pill(targetDescription, "network_target")
                PillUtil.buildSpannable(context, "$connectionPrefix ", eventPill, " ", targetPill)
            }
            TRIGGER_TYPE_SIGNAL -> {
                val ssid = (step.parameters["signal_ssid"] as? String)?.takeIf { it.isNotBlank() }
                    ?: context.getString(R.string.summary_vflow_trigger_wifi_signal_missing_ssid)
                val rawCondition = step.parameters["signal_condition"] as? String ?: SIGNAL_CONDITION_ANY_CHANGE
                val conditionPill = PillUtil.createPillFromParam(rawCondition, allInputs.find { it.id == "signal_condition" }, isModuleOption = true)
                val ssidPill = PillUtil.Pill(ssid, "signal_ssid")
                val needsThreshold = rawCondition == SIGNAL_CONDITION_LEVEL_AT_LEAST || rawCondition == SIGNAL_CONDITION_LEVEL_AT_MOST
                if (needsThreshold) {
                    val level = readNumber(step.parameters["signal_level_threshold"], 2.0).toInt().coerceIn(0, 4)
                    PillUtil.buildSpannable(
                        context,
                        context.getString(R.string.summary_vflow_trigger_wifi_signal_prefix),
                        " ",
                        ssidPill,
                        " ",
                        conditionPill,
                        " ",
                        PillUtil.Pill(level.toString(), "signal_level_threshold"),
                        " ",
                        context.getString(R.string.summary_vflow_trigger_wifi_signal_level_suffix)
                    )
                } else {
                    PillUtil.buildSpannable(
                        context,
                        context.getString(R.string.summary_vflow_trigger_wifi_signal_prefix),
                        " ",
                        ssidPill,
                        " ",
                        conditionPill
                    )
                }
            }
            else -> {
                val rawEvent = step.parameters["state_event"] as? String ?: STATE_EVENT_ON
                val eventPill = PillUtil.createPillFromParam(rawEvent, allInputs.find { it.id == "state_event" }, isModuleOption = true)
                PillUtil.buildSpannable(context, "$statePrefix ", eventPill)
            }
        }
    }
    override suspend fun execute(
        context: ExecutionContext,
        onProgress: suspend (ProgressUpdate) -> Unit
    ): ExecutionResult {
        onProgress(ProgressUpdate(appContext.getString(R.string.msg_vflow_trigger_wifi_triggered)))
        val triggerData = context.triggerData
        val data = triggerData as? VDictionary
        val ssid = data?.raw?.get("ssid") as? VString ?: triggerData as? VString ?: VString("")
        val bssid = data?.raw?.get("bssid") as? VString ?: context.getVariable("bssid") as? VString ?: VString("")
        return ExecutionResult.Success(outputs = mapOf(
            "ssid" to ssid,
            "bssid" to bssid,
            "rssi" to (data?.raw?.get("rssi") as? VNumber ?: VNumber(0)),
            "signal_level" to (data?.raw?.get("signal_level") as? VNumber ?: VNumber(-1)),
            "previous_signal_level" to (data?.raw?.get("previous_signal_level") as? VNumber ?: VNumber(-1)),
            "is_visible" to (data?.raw?.get("is_visible") as? VBoolean ?: VBoolean(false)),
            "previous_is_visible" to (data?.raw?.get("previous_is_visible") as? VBoolean ?: VBoolean(false)),
            "scan_mode" to (data?.raw?.get("scan_mode") as? VString ?: VString("")),
            "scan_source" to (data?.raw?.get("scan_source") as? VString ?: VString(""))
        ))
    }

    private fun readNumber(value: Any?, defaultValue: Double): Double {
        return when (value) {
            is Number -> value.toDouble()
            is String -> value.toDoubleOrNull() ?: defaultValue
            else -> defaultValue
        }
    }
}
