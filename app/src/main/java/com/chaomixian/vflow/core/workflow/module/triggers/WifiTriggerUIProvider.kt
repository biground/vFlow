// 文件: main/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiTriggerUIProvider.kt
package com.chaomixian.vflow.core.workflow.module.triggers

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.wifi.WifiManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.core.view.isVisible
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.module.CustomEditorViewHolder
import com.chaomixian.vflow.core.module.ModuleUIProvider
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.core.workflow.module.triggers.handlers.WifiTriggerHandler
import com.chaomixian.vflow.services.ShellManager
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WifiTriggerUIProvider : ModuleUIProvider {
    companion object {
        private const val MANUAL_INPUT_SENTINEL = "__manual_input__"
    }

    private class EditorViewHolder(view: View) : CustomEditorViewHolder(view) {
        val triggerTypeRg: RadioGroup = view.findViewById(R.id.rg_trigger_type)
        val connectionRb: RadioButton = view.findViewById(R.id.rb_connection_change)
        val stateRb: RadioButton = view.findViewById(R.id.rb_state_change)
        val signalRb: RadioButton = view.findViewById(R.id.rb_signal_change)

        val connectionOptionsContainer: View = view.findViewById(R.id.container_connection_options)
        val connectionEventCg: ChipGroup = view.findViewById(R.id.cg_connection_event)
        val connectChip: Chip = view.findViewById(R.id.chip_connect)
        val disconnectChip: Chip = view.findViewById(R.id.chip_disconnect)
        val networkTextView: TextView = view.findViewById(R.id.text_selected_wifi_network)
        val selectNetworkButton: Button = view.findViewById(R.id.button_select_wifi_network)

        val stateOptionsContainer: View = view.findViewById(R.id.container_state_options)
        val stateEventCg: ChipGroup = view.findViewById(R.id.cg_state_event)
        val stateOnChip: Chip = view.findViewById(R.id.chip_state_on)
        val stateOffChip: Chip = view.findViewById(R.id.chip_state_off)

        val signalOptionsContainer: View = view.findViewById(R.id.container_signal_options)
        val signalSsidEdit: EditText = view.findViewById(R.id.edit_signal_ssid)
        val selectSavedNetworkButton: Button = view.findViewById(R.id.button_select_saved_wifi_network)
        val signalModeCg: ChipGroup = view.findViewById(R.id.cg_signal_mode)
        val signalModePassiveChip: Chip = view.findViewById(R.id.chip_signal_mode_passive)
        val signalModePreciseChip: Chip = view.findViewById(R.id.chip_signal_mode_precise)
        val signalConditionSpinner: Spinner = view.findViewById(R.id.spinner_signal_condition)
        val signalThresholdContainer: View = view.findViewById(R.id.container_signal_threshold)
        val signalLevelSpinner: Spinner = view.findViewById(R.id.spinner_signal_level_threshold)
        val signalCooldownEdit: EditText = view.findViewById(R.id.edit_signal_cooldown)
        val preciseScanIntervalContainer: View = view.findViewById(R.id.container_precise_scan_interval)
        val preciseScanIntervalEdit: EditText = view.findViewById(R.id.edit_precise_scan_interval)
    }

    override fun createEditor(
        context: Context,
        parent: ViewGroup,
        currentParameters: Map<String, Any?>,
        onParametersChanged: () -> Unit,
        onMagicVariableRequested: ((String) -> Unit)?,
        allSteps: List<ActionStep>?,
        onStartActivityForResult: ((Intent, (Int, Intent?) -> Unit) -> Unit)?
    ): CustomEditorViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.partial_wifi_trigger_editor, parent, false)
        val holder = EditorViewHolder(view)
        val inputsById = WifiTriggerModule().getInputs().associateBy { it.id }

        // Restore state
        val rawTriggerType = currentParameters["trigger_type"] as? String ?: WifiTriggerModule.TRIGGER_TYPE_CONNECTION
        val triggerType = inputsById["trigger_type"]?.normalizeEnumValue(rawTriggerType) ?: rawTriggerType
        when (triggerType) {
            WifiTriggerModule.TRIGGER_TYPE_STATE -> holder.stateRb.isChecked = true
            WifiTriggerModule.TRIGGER_TYPE_SIGNAL -> holder.signalRb.isChecked = true
            else -> holder.connectionRb.isChecked = true
        }

        val rawConnectionEvent = currentParameters["connection_event"] as? String ?: WifiTriggerModule.CONNECTION_EVENT_CONNECTED
        val connectionEvent = inputsById["connection_event"]?.normalizeEnumValue(rawConnectionEvent) ?: rawConnectionEvent
        if (connectionEvent == WifiTriggerModule.CONNECTION_EVENT_CONNECTED) holder.connectChip.isChecked = true else holder.disconnectChip.isChecked = true

        val rawStateEvent = currentParameters["state_event"] as? String ?: WifiTriggerModule.STATE_EVENT_ON
        val stateEvent = inputsById["state_event"]?.normalizeEnumValue(rawStateEvent) ?: rawStateEvent
        if (stateEvent == WifiTriggerModule.STATE_EVENT_ON) holder.stateOnChip.isChecked = true else holder.stateOffChip.isChecked = true

        val currentTarget = currentParameters["network_target"] as? String ?: WifiTriggerHandler.ANY_WIFI_TARGET
        updateSelectedNetworkText(context, holder, currentTarget)

        holder.signalSsidEdit.setText(currentParameters["signal_ssid"] as? String ?: "")
        val rawSignalMode = currentParameters["signal_mode"] as? String ?: WifiTriggerModule.SIGNAL_MODE_PASSIVE
        val signalMode = inputsById["signal_mode"]?.normalizeEnumValue(rawSignalMode) ?: rawSignalMode
        if (signalMode == WifiTriggerModule.SIGNAL_MODE_PRECISE) holder.signalModePreciseChip.isChecked = true else holder.signalModePassiveChip.isChecked = true
        setupSignalConditionSpinner(context, holder, currentParameters, inputsById)
        setupSignalLevelSpinner(holder, currentParameters)
        holder.signalCooldownEdit.setText(readNumber(currentParameters["signal_cooldown_seconds"], WifiTriggerModule.DEFAULT_SIGNAL_COOLDOWN_SECONDS).toInt().toString())
        holder.preciseScanIntervalEdit.setText(readNumber(currentParameters["precise_scan_interval_minutes"], WifiTriggerModule.DEFAULT_PRECISE_SCAN_INTERVAL_MINUTES).toInt().toString())

        updateVisibility(holder)

        // Listeners
        holder.triggerTypeRg.setOnCheckedChangeListener { _, _ ->
            updateVisibility(holder)
            onParametersChanged()
        }
        holder.connectionEventCg.setOnCheckedChangeListener { _, _ -> onParametersChanged() }
        holder.stateEventCg.setOnCheckedChangeListener { _, _ -> onParametersChanged() }
        holder.signalModeCg.setOnCheckedChangeListener { _, _ ->
            updateVisibility(holder)
            onParametersChanged()
        }
        val signalConditionInput = inputsById["signal_condition"]
        holder.signalConditionSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                holder.signalConditionSpinner.tag = signalConditionInput?.options?.getOrNull(position)
                    ?: WifiTriggerModule.SIGNAL_CONDITION_ANY_CHANGE
                updateVisibility(holder)
                onParametersChanged()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }
        holder.signalLevelSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                onParametersChanged()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }
        holder.signalSsidEdit.addTextChangedListener(SimpleTextWatcher { onParametersChanged() })
        holder.signalCooldownEdit.addTextChangedListener(SimpleTextWatcher { onParametersChanged() })
        holder.preciseScanIntervalEdit.addTextChangedListener(SimpleTextWatcher { onParametersChanged() })
        holder.selectSavedNetworkButton.setOnClickListener {
            showSavedNetworkSelectionDialog(context, holder, onParametersChanged)
        }
        val networkClickListener = View.OnClickListener { showNetworkSelectionDialog(context, holder, onParametersChanged) }
        holder.selectNetworkButton.setOnClickListener(networkClickListener)
        holder.networkTextView.setOnClickListener(networkClickListener)

        return holder
    }

    override fun readFromEditor(holder: CustomEditorViewHolder): Map<String, Any?> {
        val h = holder as EditorViewHolder
        val triggerType = when {
            h.signalRb.isChecked -> WifiTriggerModule.TRIGGER_TYPE_SIGNAL
            h.stateRb.isChecked -> WifiTriggerModule.TRIGGER_TYPE_STATE
            else -> WifiTriggerModule.TRIGGER_TYPE_CONNECTION
        }
        val selectedNetworkTarget = h.networkTextView.tag as? String ?: WifiTriggerHandler.ANY_WIFI_TARGET

        return mapOf(
            "trigger_type" to triggerType,
            "connection_event" to if (h.connectChip.isChecked) WifiTriggerModule.CONNECTION_EVENT_CONNECTED else WifiTriggerModule.CONNECTION_EVENT_DISCONNECTED,
            "state_event" to if (h.stateOnChip.isChecked) WifiTriggerModule.STATE_EVENT_ON else WifiTriggerModule.STATE_EVENT_OFF,
            "network_target" to selectedNetworkTarget,
            "signal_ssid" to h.signalSsidEdit.text.toString().trim(),
            "signal_mode" to if (h.signalModePreciseChip.isChecked) WifiTriggerModule.SIGNAL_MODE_PRECISE else WifiTriggerModule.SIGNAL_MODE_PASSIVE,
            "signal_condition" to (h.signalConditionSpinner.tag as? String ?: WifiTriggerModule.SIGNAL_CONDITION_ANY_CHANGE),
            "signal_level_threshold" to (h.signalLevelSpinner.selectedItemPosition).coerceIn(0, 4).toDouble(),
            "signal_cooldown_seconds" to readNumber(h.signalCooldownEdit.text?.toString(), WifiTriggerModule.DEFAULT_SIGNAL_COOLDOWN_SECONDS).coerceAtLeast(0.0),
            "precise_scan_interval_minutes" to readNumber(h.preciseScanIntervalEdit.text?.toString(), WifiTriggerModule.DEFAULT_PRECISE_SCAN_INTERVAL_MINUTES).coerceAtLeast(1.0)
        )
    }

    private fun updateVisibility(holder: EditorViewHolder) {
        val isConnectionChange = holder.connectionRb.isChecked
        val isStateChange = holder.stateRb.isChecked
        val isSignalChange = holder.signalRb.isChecked
        holder.connectionOptionsContainer.isVisible = isConnectionChange
        holder.stateOptionsContainer.isVisible = isStateChange
        holder.signalOptionsContainer.isVisible = isSignalChange
        val signalCondition = holder.signalConditionSpinner.tag as? String ?: WifiTriggerModule.SIGNAL_CONDITION_ANY_CHANGE
        holder.signalThresholdContainer.isVisible = isSignalChange && (
            signalCondition == WifiTriggerModule.SIGNAL_CONDITION_LEVEL_AT_LEAST ||
                signalCondition == WifiTriggerModule.SIGNAL_CONDITION_LEVEL_AT_MOST
            )
        holder.preciseScanIntervalContainer.isVisible = isSignalChange && holder.signalModePreciseChip.isChecked
    }

    @SuppressLint("MissingPermission")
    private fun showNetworkSelectionDialog(context: Context, holder: EditorViewHolder, onParametersChanged: () -> Unit) {
        val options = mutableListOf(
            context.getString(R.string.summary_vflow_trigger_wifi_any_wifi) to WifiTriggerHandler.ANY_WIFI_TARGET
        )
        try {
            val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
            if (wifiManager.isWifiEnabled) {
                val connectionInfo = wifiManager.connectionInfo
                val ssid = connectionInfo?.ssid?.trim('"')
                if (!ssid.isNullOrEmpty() && ssid != "<unknown ssid>") {
                    options.add(ssid to ssid)
                }
            }
        } catch (e: Exception) { /* ignore */ }
        options.add(context.getString(R.string.option_wifi_trigger_manual_input) to MANUAL_INPUT_SENTINEL)

        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.button_select_network)
            .setItems(options.map { it.first }.toTypedArray()) { _, which ->
                val selected = options[which]
                if (selected.second == MANUAL_INPUT_SENTINEL) {
                    showManualSsidInputDialog(context, holder, onParametersChanged)
                } else {
                    updateSelectedNetworkText(context, holder, selected.second)
                    onParametersChanged()
                }
            }
            .show()
    }

    private fun showManualSsidInputDialog(context: Context, holder: EditorViewHolder, onParametersChanged: () -> Unit) {
        val editText = EditText(context).apply {
            hint = context.getString(R.string.hint_wifi_trigger_manual_ssid)
        }
        val container = FrameLayout(context).apply {
            setPadding(48, 16, 48, 16)
            addView(editText)
        }
        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.dialog_wifi_trigger_manual_ssid_title)
            .setView(container)
            .setPositiveButton(android.R.string.ok) { _, _ ->
                val ssid = editText.text.toString().trim()
                if (ssid.isNotBlank()) {
                    updateSelectedNetworkText(context, holder, ssid)
                    onParametersChanged()
                }
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    private fun showSavedNetworkSelectionDialog(context: Context, holder: EditorViewHolder, onParametersChanged: () -> Unit) {
        holder.selectSavedNetworkButton.isEnabled = false
        CoroutineScope(Dispatchers.Main).launch {
            val savedSsids = withContext(Dispatchers.IO) {
                runCatching {
                    val output = ShellManager.execShellCommand(
                        context.applicationContext,
                        "cmd wifi list-networks",
                        ShellManager.ShellMode.AUTO
                    )
                    WifiSavedNetworkParser.parseListNetworksOutput(output)
                }.getOrDefault(emptyList())
            }
            holder.selectSavedNetworkButton.isEnabled = true

            if (savedSsids.isEmpty()) {
                Toast.makeText(
                    context,
                    context.getString(R.string.toast_saved_wifi_networks_unavailable),
                    Toast.LENGTH_SHORT
                ).show()
                return@launch
            }

            MaterialAlertDialogBuilder(context)
                .setTitle(R.string.button_select_saved_wifi_network)
                .setItems(savedSsids.toTypedArray()) { _, which ->
                    holder.signalSsidEdit.setText(savedSsids[which])
                    onParametersChanged()
                }
                .show()
        }
    }

    private fun updateSelectedNetworkText(context: Context, holder: EditorViewHolder, target: String) {
        holder.networkTextView.tag = target
        holder.networkTextView.text = if (target == WifiTriggerHandler.ANY_WIFI_TARGET) {
            context.getString(R.string.summary_vflow_trigger_wifi_any_wifi)
        } else {
            target
        }
    }

    override fun getHandledInputIds(): Set<String> = setOf(
        "trigger_type",
        "connection_event",
        "state_event",
        "network_target",
        "signal_ssid",
        "signal_mode",
        "signal_condition",
        "signal_level_threshold",
        "signal_cooldown_seconds",
        "precise_scan_interval_minutes"
    )

    override fun createPreview(
        context: Context, parent: ViewGroup, step: ActionStep, allSteps: List<ActionStep>,
        onStartActivityForResult: ((Intent, (resultCode: Int, data: Intent?) -> Unit) -> Unit)?
    ): View? = null

    private fun setupSignalConditionSpinner(
        context: Context,
        holder: EditorViewHolder,
        currentParameters: Map<String, Any?>,
        inputsById: Map<String, com.chaomixian.vflow.core.module.InputDefinition>
    ) {
        val input = inputsById["signal_condition"] ?: return
        val labels = input.getLocalizedOptions(context)
        holder.signalConditionSpinner.adapter = ArrayAdapter(
            context,
            android.R.layout.simple_spinner_dropdown_item,
            labels
        )
        val rawCondition = currentParameters["signal_condition"] as? String ?: WifiTriggerModule.SIGNAL_CONDITION_ANY_CHANGE
        val condition = input.normalizeEnumValue(rawCondition) ?: rawCondition
        val index = input.options.indexOf(condition).takeIf { it >= 0 } ?: 0
        holder.signalConditionSpinner.setSelection(index)
        holder.signalConditionSpinner.tag = input.options.getOrElse(index) { WifiTriggerModule.SIGNAL_CONDITION_ANY_CHANGE }
    }

    private fun setupSignalLevelSpinner(holder: EditorViewHolder, currentParameters: Map<String, Any?>) {
        val levels = (0..4).map { it.toString() }
        holder.signalLevelSpinner.adapter = ArrayAdapter(
            holder.view.context,
            android.R.layout.simple_spinner_dropdown_item,
            levels
        )
        val level = readNumber(currentParameters["signal_level_threshold"], 2.0).toInt().coerceIn(0, 4)
        holder.signalLevelSpinner.setSelection(level)
    }

    private fun readNumber(value: Any?, defaultValue: Double): Double {
        return when (value) {
            is Number -> value.toDouble()
            is String -> value.toDoubleOrNull() ?: defaultValue
            else -> defaultValue
        }
    }
}
