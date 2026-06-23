package com.chaomixian.vflow.core.workflow.module.triggers.handlers

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import com.chaomixian.vflow.core.logging.DebugLogger
import com.chaomixian.vflow.core.workflow.model.TriggerSpec
import com.chaomixian.vflow.core.workflow.module.triggers.PressureChangeDetector
import com.chaomixian.vflow.core.workflow.module.triggers.PressureChangeTriggerData
import com.chaomixian.vflow.core.workflow.module.triggers.PressureChangeTriggerModule
import com.chaomixian.vflow.core.workflow.module.triggers.PressureTriggerPreferences
import java.util.ArrayDeque
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList

class PressureChangeTriggerHandler : BaseTriggerHandler(), SensorEventListener {
    private val triggers = CopyOnWriteArrayList<TriggerSpec>()
    private val detectors = ConcurrentHashMap<String, PressureChangeDetector>()
    private val pressureWindow = ArrayDeque<Float>()
    private var sensorManager: SensorManager? = null
    private var appContext: Context? = null
    private var registered = false

    override fun start(context: Context) {
        super.start(context)
        appContext = context.applicationContext
        sensorManager = context.applicationContext.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
    }

    override fun stop(context: Context) {
        stopListening()
        triggers.clear()
        detectors.clear()
        pressureWindow.clear()
        appContext = null
        super.stop(context)
    }

    override fun addTrigger(context: Context, trigger: TriggerSpec) {
        val shouldStart = triggers.isEmpty()
        triggers.removeAll { it.triggerId == trigger.triggerId }
        triggers.add(trigger)
        detectors[trigger.triggerId] = createDetector(context, trigger)
        if (shouldStart) {
            startListening(context)
        }
    }

    override fun removeTrigger(context: Context, triggerId: String) {
        triggers.removeAll { it.triggerId == triggerId }
        detectors.remove(triggerId)
        if (triggers.isEmpty()) {
            stopListening()
        }
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type != Sensor.TYPE_PRESSURE || event.values.isEmpty()) return
        val smoothedPressure = addAndAverage(event.values[0])
        val now = SystemClock.elapsedRealtime()
        val context = appContext ?: return
        triggers.forEach { trigger ->
            val detector = detectors.getOrPut(trigger.triggerId) { createDetector(context, trigger) }
            val pressureEvent = detector.onPressureSample(smoothedPressure, now) ?: return@forEach
            if (!directionMatches(trigger, pressureEvent.direction.id)) return@forEach

            DebugLogger.i(
                TAG,
                "触发工作流 '${trigger.workflowName}'，方向: ${pressureEvent.direction.id}, 气压: ${pressureEvent.pressure}"
            )
            executeTrigger(
                context,
                trigger,
                PressureChangeTriggerData(
                    direction = pressureEvent.direction.id,
                    pressure = pressureEvent.pressure,
                    pressureDelta = pressureEvent.pressureDelta,
                )
            )
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

    private fun startListening(context: Context) {
        if (registered) return
        appContext = context.applicationContext
        val manager = sensorManager
            ?: context.applicationContext.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
            ?: run {
                DebugLogger.w(TAG, "无法获取 SensorManager，气压变化触发器不会启动。")
                return
            }
        sensorManager = manager
        val pressureSensor = manager.getDefaultSensor(Sensor.TYPE_PRESSURE)
        if (pressureSensor == null) {
            DebugLogger.w(TAG, "设备不支持气压传感器，气压变化触发器不会启动。")
            return
        }

        val success = manager.registerListener(
            this,
            pressureSensor,
            SensorManager.SENSOR_DELAY_NORMAL,
            Handler(Looper.getMainLooper())
        )
        registered = success
        if (success) {
            DebugLogger.i(TAG, "气压传感器监听已启动")
        } else {
            DebugLogger.w(TAG, "气压传感器监听注册失败")
        }
    }

    private fun stopListening() {
        if (!registered) return
        sensorManager?.unregisterListener(this)
        registered = false
        pressureWindow.clear()
        DebugLogger.d(TAG, "气压传感器监听已停止")
    }

    private fun createDetector(context: Context, trigger: TriggerSpec): PressureChangeDetector {
        val cooldownSeconds = PressureChangeTriggerModule.normalizeCooldownSeconds(
            trigger.parameters[PressureChangeTriggerModule.INPUT_COOLDOWN_SECONDS]
        )
        return PressureChangeDetector(
            thresholdHpa = PressureTriggerPreferences.getThresholdHpa(context),
            cooldownMillis = cooldownSeconds * 1_000L,
        )
    }

    private fun directionMatches(trigger: TriggerSpec, eventDirection: String): Boolean {
        val input = PressureChangeTriggerModule().getInputs()
            .first { it.id == PressureChangeTriggerModule.INPUT_DIRECTION }
        val rawDirection = trigger.parameters[PressureChangeTriggerModule.INPUT_DIRECTION] as? String
        val configuredDirection = input.normalizeEnumValue(rawDirection)
            ?: PressureChangeTriggerModule.DIRECTION_ANY
        return configuredDirection == PressureChangeTriggerModule.DIRECTION_ANY ||
            configuredDirection == eventDirection
    }

    private fun addAndAverage(pressure: Float): Float {
        pressureWindow.addLast(pressure)
        while (pressureWindow.size > WINDOW_SIZE) {
            pressureWindow.removeFirst()
        }
        return pressureWindow.sum() / pressureWindow.size
    }

    companion object {
        private const val TAG = "PressureChangeTriggerHandler"
        private const val WINDOW_SIZE = 3
    }
}
