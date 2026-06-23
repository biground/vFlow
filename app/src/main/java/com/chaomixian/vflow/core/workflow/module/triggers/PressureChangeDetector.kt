package com.chaomixian.vflow.core.workflow.module.triggers

import kotlin.math.abs

enum class PressureChangeDirection(val id: String) {
    UP("up"),
    DOWN("down");

    companion object {
        fun fromId(id: String?): PressureChangeDirection? {
            return entries.firstOrNull { it.id == id }
        }
    }
}

data class PressureChangeEvent(
    val direction: PressureChangeDirection,
    val pressure: Float,
    val pressureDelta: Float,
)

class PressureChangeDetector(
    thresholdHpa: Float,
    private val cooldownMillis: Long,
) {
    private val thresholdHpa = PressureTriggerPreferences.normalizeThresholdHpa(thresholdHpa)
    private var baselinePressure: Float? = null
    private var lastTriggerMillis: Long? = null

    fun onPressureSample(pressureHpa: Float, nowMillis: Long): PressureChangeEvent? {
        val baseline = baselinePressure
        if (baseline == null) {
            baselinePressure = pressureHpa
            return null
        }

        val delta = pressureHpa - baseline
        if (abs(delta) < thresholdHpa) {
            return null
        }

        val lastTrigger = lastTriggerMillis
        if (lastTrigger != null && nowMillis - lastTrigger < cooldownMillis) {
            return null
        }

        val direction = if (delta > 0f) {
            PressureChangeDirection.DOWN
        } else {
            PressureChangeDirection.UP
        }

        baselinePressure = pressureHpa
        lastTriggerMillis = nowMillis
        return PressureChangeEvent(
            direction = direction,
            pressure = pressureHpa,
            pressureDelta = delta,
        )
    }
}
