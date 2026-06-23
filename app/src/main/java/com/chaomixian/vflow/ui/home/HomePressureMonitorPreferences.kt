package com.chaomixian.vflow.ui.home

import android.content.Context
import androidx.core.content.edit

object HomePressureMonitorPreferences {
    private const val PREFS_NAME = "vFlowPrefs"
    private const val KEY_HOME_PRESSURE_MONITOR_ENABLED = "homePressureMonitorEnabled"

    fun isEnabled(context: Context): Boolean {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_HOME_PRESSURE_MONITOR_ENABLED, false)
    }

    fun setEnabled(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit {
            putBoolean(KEY_HOME_PRESSURE_MONITOR_ENABLED, enabled)
        }
    }
}
