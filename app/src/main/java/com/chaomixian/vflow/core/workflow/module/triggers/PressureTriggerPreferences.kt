package com.chaomixian.vflow.core.workflow.module.triggers

import android.content.Context
import androidx.core.content.edit

object PressureTriggerPreferences {
    const val PREFS_NAME = "vFlowPrefs"
    const val KEY_PRESSURE_CHANGE_THRESHOLD_HPA = "pressureChangeThresholdHpa"
    const val DEFAULT_THRESHOLD_HPA = 0.35f
    const val MIN_THRESHOLD_HPA = 0.05f
    const val MAX_THRESHOLD_HPA = 5.00f

    fun normalizeThresholdHpa(thresholdHpa: Float): Float {
        return thresholdHpa.coerceIn(MIN_THRESHOLD_HPA, MAX_THRESHOLD_HPA)
    }

    fun getThresholdHpa(context: Context): Float {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return normalizeThresholdHpa(
            prefs.getFloat(KEY_PRESSURE_CHANGE_THRESHOLD_HPA, DEFAULT_THRESHOLD_HPA)
        )
    }

    fun setThresholdHpa(context: Context, thresholdHpa: Float) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit {
            putFloat(KEY_PRESSURE_CHANGE_THRESHOLD_HPA, normalizeThresholdHpa(thresholdHpa))
        }
    }
}
