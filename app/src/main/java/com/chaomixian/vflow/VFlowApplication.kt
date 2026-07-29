package com.chaomixian.vflow

import android.app.Application
import com.chaomixian.vflow.core.logging.CrashReportManager
import com.chaomixian.vflow.core.logging.DebugLogger
import com.chaomixian.vflow.core.logging.LogManager
import com.chaomixian.vflow.core.module.ModuleRegistry
import com.chaomixian.vflow.core.telemetry.TelemetryManager
import com.chaomixian.vflow.core.workflow.module.scripted.ModuleManager
import com.chaomixian.vflow.core.workflow.module.triggers.handlers.TriggerHandlerRegistry
import com.chaomixian.vflow.services.ExecutionNotificationManager

class VFlowApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        LogManager.initialize(applicationContext)
        DebugLogger.initialize(applicationContext)
        CrashReportManager.install(applicationContext)
        ModuleRegistry.initialize(applicationContext)
        ModuleManager.loadModules(applicationContext)
        TriggerHandlerRegistry.initialize()
        ExecutionNotificationManager.initialize(applicationContext)
        TelemetryManager.preInit(applicationContext)
        if (TelemetryManager.isEnabled(applicationContext)) {
            TelemetryManager.init(applicationContext)
        }
    }
}
