// 文件: main/java/com/chaomixian/vflow/core/workflow/module/triggers/LocationTriggerUIProvider.kt
// 描述: 位置触发器 UI 提供者，使用原生位置选择
package com.chaomixian.vflow.core.workflow.module.triggers

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.module.CustomEditorViewHolder
import com.chaomixian.vflow.core.module.ModuleUIProvider
import com.chaomixian.vflow.core.workflow.model.ActionStep
import com.chaomixian.vflow.ui.workflow_editor.AmapLocationPickerActivity
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.slider.Slider
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class LocationTriggerUIProvider : ModuleUIProvider {

    private class EditorViewHolder(view: View) : CustomEditorViewHolder(view) {
        val chipGroup: ChipGroup = view.findViewById(R.id.chip_group_event)
        val chipEnter: Chip = view.findViewById(R.id.chip_enter)
        val chipExit: Chip = view.findViewById(R.id.chip_exit)

        val latitudeInput: EditText = view.findViewById(R.id.input_latitude)
        val longitudeInput: EditText = view.findViewById(R.id.input_longitude)
        val radiusSlider: Slider = view.findViewById(R.id.slider_radius)
        val radiusText: TextView = view.findViewById(R.id.text_radius)
        val locationNameInput: EditText = view.findViewById(R.id.input_location_name)
        val selectedFenceText: TextView = view.findViewById(R.id.text_selected_fence)
        val selectFenceButton: Button = view.findViewById(R.id.button_select_location_fence)
        val getCurrentLocationButton: Button = view.findViewById(R.id.button_get_current_location)
        val pickLocationOnMapButton: Button = view.findViewById(R.id.button_pick_location_on_map)
        var selectedFenceId: String = ""
        var fenceStore: LocationFenceStore? = null
    }

    override fun getHandledInputIds(): Set<String> {
        return setOf("event", "fence_id", "latitude", "longitude", "radius", "location_name")
    }

    override fun createPreview(
        context: Context,
        parent: ViewGroup,
        step: ActionStep,
        allSteps: List<ActionStep>,
        onStartActivityForResult: ((Intent, (Int, Intent?) -> Unit) -> Unit)?
    ): View? = null

    override fun createEditor(
        context: Context,
        parent: ViewGroup,
        currentParameters: Map<String, Any?>,
        onParametersChanged: () -> Unit,
        onMagicVariableRequested: ((String) -> Unit)?,
        allSteps: List<ActionStep>?,
        onStartActivityForResult: ((Intent, (Int, Intent?) -> Unit) -> Unit)?
    ): CustomEditorViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.partial_location_trigger_editor, parent, false)
        val holder = EditorViewHolder(view)

        // 恢复已有参数
        val event = currentParameters["event"] as? String ?: LocationTriggerModule.EVENT_ENTER
        val latitude = LocationTriggerConfigResolver.numberParameter(currentParameters, "latitude") ?: 39.9042
        val longitude = LocationTriggerConfigResolver.numberParameter(currentParameters, "longitude") ?: 116.4074
        val radius = LocationTriggerConfigResolver.numberParameter(currentParameters, "radius") ?: 500.0
        val locationName = currentParameters["location_name"] as? String ?: ""
        val fenceId = currentParameters["fence_id"] as? String ?: ""
        val fenceStore = LocationFenceStore(context)
        holder.fenceStore = fenceStore
        holder.selectedFenceId = fenceId

        // 设置事件选择
        if (event == LocationTriggerModule.EVENT_ENTER) {
            holder.chipEnter.isChecked = true
        } else {
            holder.chipExit.isChecked = true
        }

        // 设置坐标
        holder.latitudeInput.setText(latitude.toString())
        holder.longitudeInput.setText(longitude.toString())

        // 设置半径
        holder.radiusSlider.value = radius.toFloat()
        holder.radiusText.text = "${radius.toInt()} 米"

        // 设置位置名称
        holder.locationNameInput.setText(locationName)
        updateSelectedFenceText(context, holder)

        // 监听事件变化
        holder.chipGroup.setOnCheckedChangeListener { _, _ ->
            onParametersChanged()
        }

        // 监听半径变化
        holder.radiusSlider.addOnChangeListener { _, value, _ ->
            holder.radiusText.text = "${value.toInt()} 米"
            onParametersChanged()
        }

        // 监听文本输入变化
        holder.latitudeInput.setOnTextChangedListener {
            onParametersChanged()
        }
        holder.longitudeInput.setOnTextChangedListener {
            onParametersChanged()
        }
        holder.locationNameInput.setOnTextChangedListener {
            onParametersChanged()
        }
        holder.selectFenceButton.setOnClickListener {
            showFenceSelectionDialog(context, holder, onParametersChanged)
        }

        // 获取当前位置按钮
        holder.getCurrentLocationButton.setOnClickListener {
            showLocationOptionsDialog(context, holder, onParametersChanged)
        }
        holder.pickLocationOnMapButton.setOnClickListener {
            val launcher = onStartActivityForResult ?: return@setOnClickListener
            val intent = AmapLocationPickerActivity.createIntent(
                context = context,
                latitude = holder.latitudeInput.text.toString().toDoubleOrNull() ?: 39.9042,
                longitude = holder.longitudeInput.text.toString().toDoubleOrNull() ?: 116.4074,
                radius = holder.radiusSlider.value.toDouble(),
                locationName = holder.locationNameInput.text.toString()
            )
            launcher(intent) { resultCode, data ->
                if (resultCode != android.app.Activity.RESULT_OK || data == null) return@launcher
                val selectedLatitude = data.getDoubleExtra(
                    AmapLocationPickerActivity.EXTRA_LATITUDE,
                    39.9042
                )
                val selectedLongitude = data.getDoubleExtra(
                    AmapLocationPickerActivity.EXTRA_LONGITUDE,
                    116.4074
                )
                val selectedName = data.getStringExtra(
                    AmapLocationPickerActivity.EXTRA_LOCATION_NAME
                ).orEmpty()
                holder.latitudeInput.setText(String.format("%.6f", selectedLatitude))
                holder.longitudeInput.setText(String.format("%.6f", selectedLongitude))
                if (selectedName.isNotBlank()) {
                    holder.locationNameInput.setText(selectedName)
                }
                autoSaveFence(holder)
                updateSelectedFenceText(context, holder)
                onParametersChanged()
            }
        }

        return holder
    }

    override fun readFromEditor(holder: CustomEditorViewHolder): Map<String, Any?> {
        val editorHolder = holder as EditorViewHolder

        val event = if (editorHolder.chipEnter.isChecked) {
            LocationTriggerModule.EVENT_ENTER
        } else {
            LocationTriggerModule.EVENT_EXIT
        }
        val latitude = editorHolder.latitudeInput.text.toString().toDoubleOrNull() ?: 39.9042
        val longitude = editorHolder.longitudeInput.text.toString().toDoubleOrNull() ?: 116.4074
        val radius = editorHolder.radiusSlider.value.toDouble()
        val locationName = editorHolder.locationNameInput.text.toString()
        val selectedFenceId = autoSaveFence(editorHolder)

        return mapOf(
            "event" to event,
            "fence_id" to selectedFenceId,
            "latitude" to latitude,
            "longitude" to longitude,
            "radius" to radius,
            "location_name" to locationName
        )
    }

    private fun showLocationOptionsDialog(context: Context, holder: EditorViewHolder, onParametersChanged: () -> Unit) {
        val options = arrayOf("使用高德定位", "使用高德高精度定位")
        MaterialAlertDialogBuilder(context)
            .setTitle("获取位置")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> getCurrentLocation(context, holder, false, onParametersChanged)
                    1 -> getCurrentLocation(context, holder, true, onParametersChanged)
                }
            }
            .show()
    }

    private fun getCurrentLocation(context: Context, holder: EditorViewHolder, useGPS: Boolean, onParametersChanged: () -> Unit) {
        // 检查权限
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            MaterialAlertDialogBuilder(context)
                .setTitle("需要位置权限")
                .setMessage("请先授予应用位置权限，然后重试。")
                .setPositiveButton("确定", null)
                .show()
            return
        }

        try {
            val provider = AmapLocationProvider(context)
            provider.requestOnce(
                mode = if (useGPS) {
                    AmapLocationProvider.Mode.HIGH_ACCURACY
                } else {
                    AmapLocationProvider.Mode.BALANCED
                },
                onLocation = { location ->
                holder.latitudeInput.setText(String.format("%.6f", location.latitude))
                holder.longitudeInput.setText(String.format("%.6f", location.longitude))
                autoSaveFence(holder)
                updateSelectedFenceText(context, holder)
                onParametersChanged()

                MaterialAlertDialogBuilder(context)
                    .setTitle("位置获取成功")
                    .setMessage("已获取当前位置：\n纬度: ${String.format("%.6f", location.latitude)}\n经度: ${String.format("%.6f", location.longitude)}")
                    .setPositiveButton("确定", null)
                    .show()
                },
                onError = { error ->
                    MaterialAlertDialogBuilder(context)
                        .setTitle("无法获取位置")
                        .setMessage(error)
                        .setPositiveButton("确定", null)
                        .show()
                }
            )
        } catch (e: SecurityException) {
            MaterialAlertDialogBuilder(context)
                .setTitle("权限错误")
                .setMessage("缺少位置权限")
                .setPositiveButton("确定", null)
                .show()
        } catch (e: Exception) {
            MaterialAlertDialogBuilder(context)
                .setTitle("错误")
                .setMessage("获取位置失败: ${e.message}")
                .setPositiveButton("确定", null)
                .show()
        }
    }

    private fun showFenceSelectionDialog(
        context: Context,
        holder: EditorViewHolder,
        onParametersChanged: () -> Unit
    ) {
        val fences = holder.fenceStore?.getAll().orEmpty()
        if (fences.isEmpty()) {
            MaterialAlertDialogBuilder(context)
                .setTitle(R.string.settings_location_fences)
                .setMessage(R.string.settings_location_fences_empty)
                .setPositiveButton(R.string.common_ok, null)
                .show()
            return
        }
        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.settings_location_fences)
            .setItems(fences.map { it.name }.toTypedArray()) { _, which ->
                val fence = fences[which]
                holder.selectedFenceId = fence.id
                holder.latitudeInput.setText(String.format("%.6f", fence.latitude))
                holder.longitudeInput.setText(String.format("%.6f", fence.longitude))
                holder.radiusSlider.value = fence.radiusMeters.toFloat()
                holder.radiusText.text = "${fence.radiusMeters.toInt()} 米"
                holder.locationNameInput.setText(fence.name)
                updateSelectedFenceText(context, holder)
                onParametersChanged()
            }
            .show()
    }

    private fun updateSelectedFenceText(context: Context, holder: EditorViewHolder) {
        val selectedFence = holder.selectedFenceId.takeIf { it.isNotBlank() }
            ?.let { holder.fenceStore?.findById(it) }
        holder.selectedFenceText.text = selectedFence?.name
            ?: context.getString(R.string.location_trigger_fence_auto_save_hint)
    }

    private fun autoSaveFence(holder: EditorViewHolder): String {
        val latitude = holder.latitudeInput.text.toString().toDoubleOrNull() ?: 39.9042
        val longitude = holder.longitudeInput.text.toString().toDoubleOrNull() ?: 116.4074
        val radius = holder.radiusSlider.value.toDouble()
        val name = holder.locationNameInput.text.toString().ifBlank { "位置围栏" }
        val saved = holder.fenceStore?.upsert(
            ResolvedLocationFence(
                id = holder.selectedFenceId.takeIf { it.isNotBlank() },
                name = name,
                latitude = latitude,
                longitude = longitude,
                radiusMeters = radius
            )
        )
        holder.selectedFenceId = saved?.id.orEmpty()
        saved?.let {
            holder.selectedFenceText.text = it.name
        }
        return holder.selectedFenceId
    }
}

// 扩展函数：为 EditText 添加文本变化监听
private fun EditText.setOnTextChangedListener(callback: () -> Unit) {
    addTextChangedListener(object : android.text.TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            callback()
        }
        override fun afterTextChanged(s: android.text.Editable?) {}
    })
}
