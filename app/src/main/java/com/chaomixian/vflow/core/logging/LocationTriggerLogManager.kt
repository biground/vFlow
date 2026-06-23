package com.chaomixian.vflow.core.logging

import android.content.Context
import androidx.core.content.edit
import com.chaomixian.vflow.ui.main.MainActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class LocationTriggerLogEntry(
    val timestamp: Long,
    val level: LocationTriggerLogLevel,
    val message: String,
)

enum class LocationTriggerLogLevel {
    DEBUG,
    INFO,
    WARNING,
    ERROR,
}

object LocationTriggerLogManager {
    private const val PREFS_NAME = MainActivity.LOG_PREFS_NAME
    private const val LOGS_KEY = "location_trigger_logs"
    private const val MAX_LOGS = 120

    private val gson = Gson()

    fun d(message: String) = addLog(LocationTriggerLogLevel.DEBUG, message)

    fun i(message: String) = addLog(LocationTriggerLogLevel.INFO, message)

    fun w(message: String) = addLog(LocationTriggerLogLevel.WARNING, message)

    fun e(message: String) = addLog(LocationTriggerLogLevel.ERROR, message)

    @Synchronized
    fun addLog(level: LocationTriggerLogLevel, message: String) {
        val context = contextOrNull() ?: return
        val logs = getLogs(context).toMutableList()
        logs.add(
            0,
            LocationTriggerLogEntry(
                timestamp = System.currentTimeMillis(),
                level = level,
                message = message,
            )
        )
        saveLogs(context, logs.take(MAX_LOGS))
    }

    @Synchronized
    fun getRecentLogs(limit: Int): List<LocationTriggerLogEntry> {
        val context = contextOrNull() ?: return emptyList()
        return getLogs(context).take(limit)
    }

    @Synchronized
    fun getAllLogs(): List<LocationTriggerLogEntry> {
        val context = contextOrNull() ?: return emptyList()
        return getLogs(context)
    }

    @Synchronized
    fun clearLogs() {
        val context = contextOrNull() ?: return
        saveLogs(context, emptyList())
    }

    private fun contextOrNull(): Context? {
        return runCatching { LogManager.applicationContext }.getOrNull()
    }

    private fun saveLogs(context: Context, logs: List<LocationTriggerLogEntry>) {
        val json = gson.toJson(logs)
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit {
                putString(LOGS_KEY, json)
            }
    }

    private fun getLogs(context: Context): List<LocationTriggerLogEntry> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(LOGS_KEY, null) ?: return emptyList()
        val type = object : TypeToken<List<LocationTriggerLogEntry>>() {}.type
        return try {
            val logs: List<LocationTriggerLogEntry?>? = gson.fromJson(json, type)
            logs?.mapNotNull(::sanitizeLogEntry) ?: emptyList()
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun sanitizeLogEntry(entry: LocationTriggerLogEntry?): LocationTriggerLogEntry? {
        if (entry == null) return null
        return runCatching {
            LocationTriggerLogEntry(
                timestamp = entry.timestamp,
                level = entry.level,
                message = entry.message,
            )
        }.getOrNull()
    }
}
