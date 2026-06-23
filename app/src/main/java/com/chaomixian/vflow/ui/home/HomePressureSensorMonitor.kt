package com.chaomixian.vflow.ui.home

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Handler
import android.os.Looper
import com.chaomixian.vflow.core.logging.DebugLogger

class HomePressureSensorMonitor(
    private val context: Context,
    private val onPressureChanged: (Float) -> Unit,
    private val onUnavailable: () -> Unit,
) : SensorEventListener {
    private val sensorManager = context.applicationContext.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
    private var registered = false

    fun start() {
        if (registered) return
        val manager = sensorManager
        if (manager == null) {
            DebugLogger.w(TAG, "无法获取 SensorManager，首页实时气压不可用。")
            onUnavailable()
            return
        }
        val pressureSensor = manager.getDefaultSensor(Sensor.TYPE_PRESSURE)
        if (pressureSensor == null) {
            DebugLogger.w(TAG, "设备不支持气压传感器，首页实时气压不可用。")
            onUnavailable()
            return
        }

        registered = manager.registerListener(
            this,
            pressureSensor,
            SensorManager.SENSOR_DELAY_NORMAL,
            Handler(Looper.getMainLooper())
        )
        if (!registered) {
            DebugLogger.w(TAG, "首页实时气压监听注册失败。")
            onUnavailable()
        }
    }

    fun stop() {
        if (!registered) return
        sensorManager?.unregisterListener(this)
        registered = false
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type == Sensor.TYPE_PRESSURE && event.values.isNotEmpty()) {
            onPressureChanged(event.values[0])
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

    companion object {
        private const val TAG = "HomePressureSensorMonitor"
    }
}
