package com.chaomixian.vflow.core.workflow.module.system

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Handler
import android.os.Looper
import com.chaomixian.vflow.R
import com.chaomixian.vflow.core.execution.ExecutionContext
import com.chaomixian.vflow.core.module.ActionMetadata
import com.chaomixian.vflow.core.module.AiModuleMetadata
import com.chaomixian.vflow.core.module.AiModuleRiskLevel
import com.chaomixian.vflow.core.module.AiModuleUsageScope
import com.chaomixian.vflow.core.module.BaseModule
import com.chaomixian.vflow.core.module.ExecutionResult
import com.chaomixian.vflow.core.module.OutputDefinition
import com.chaomixian.vflow.core.module.ProgressUpdate
import com.chaomixian.vflow.core.types.VTypeRegistry
import com.chaomixian.vflow.core.types.basic.VNumber
import com.chaomixian.vflow.core.workflow.model.ActionStep
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.coroutines.resume

class GetPressureModule : BaseModule() {
    override val id = "vflow.system.get_pressure"

    override val metadata = ActionMetadata(
        name = "获取当前气压",
        nameStringRes = R.string.module_vflow_system_get_pressure_name,
        description = "读取设备气压计的当前气压值。",
        descriptionStringRes = R.string.module_vflow_system_get_pressure_desc,
        iconRes = R.drawable.rounded_analytics_24,
        category = "应用与系统",
        categoryId = "device"
    )

    override val aiMetadata = AiModuleMetadata(
        usageScopes = setOf(AiModuleUsageScope.TEMPORARY_WORKFLOW),
        riskLevel = AiModuleRiskLevel.READ_ONLY,
        workflowStepDescription = "Read the current barometric pressure in hPa from the device pressure sensor.",
    )

    override fun getOutputs(step: ActionStep?): List<OutputDefinition> = listOf(
        OutputDefinition(
            id = OUTPUT_PRESSURE,
            name = "当前气压",
            typeName = VTypeRegistry.NUMBER.id,
            nameStringRes = R.string.output_vflow_system_get_pressure_pressure_name
        )
    )

    override suspend fun execute(
        context: ExecutionContext,
        onProgress: suspend (ProgressUpdate) -> Unit
    ): ExecutionResult {
        val pressure = readCurrentPressure(context.applicationContext)
            ?: return ExecutionResult.Failure("读取失败", "无法读取当前气压，请确认设备支持气压计。")
        return ExecutionResult.Success(mapOf(OUTPUT_PRESSURE to VNumber(pressure.toDouble())))
    }

    override fun getSummary(context: Context, step: ActionStep): CharSequence {
        return context.getString(R.string.summary_vflow_system_get_pressure_prefix)
    }

    private suspend fun readCurrentPressure(context: Context): Float? {
        val sensorManager = context.applicationContext.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
            ?: return null
        val pressureSensor = sensorManager.getDefaultSensor(Sensor.TYPE_PRESSURE) ?: return null

        return withTimeoutOrNull(READ_TIMEOUT_MS) {
            suspendCancellableCoroutine { continuation ->
                val listener = object : SensorEventListener {
                    override fun onSensorChanged(event: SensorEvent) {
                        if (event.sensor.type != Sensor.TYPE_PRESSURE || event.values.isEmpty()) return
                        sensorManager.unregisterListener(this)
                        if (continuation.isActive) {
                            continuation.resume(event.values[0])
                        }
                    }

                    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
                }
                continuation.invokeOnCancellation {
                    sensorManager.unregisterListener(listener)
                }
                val registered = sensorManager.registerListener(
                    listener,
                    pressureSensor,
                    SensorManager.SENSOR_DELAY_NORMAL,
                    Handler(Looper.getMainLooper())
                )
                if (!registered && continuation.isActive) {
                    continuation.resume(null)
                }
            }
        }
    }

    companion object {
        private const val OUTPUT_PRESSURE = "pressure"
        private const val READ_TIMEOUT_MS = 5_000L
    }
}
