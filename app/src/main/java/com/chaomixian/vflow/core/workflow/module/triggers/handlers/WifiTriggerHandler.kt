// 文件: main/java/com/chaomixian/vflow/core/workflow/module/triggers/handlers/WifiTriggerHandler.kt
// 描述: 增加了对 Wi-Fi 开关状态的监听，现在能同时处理两种类型的触发事件。
package com.chaomixian.vflow.core.workflow.module.triggers.handlers

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.net.wifi.WifiManager
import com.chaomixian.vflow.core.logging.DebugLogger
import com.chaomixian.vflow.core.types.basic.VBoolean
import com.chaomixian.vflow.core.types.basic.VDictionary
import com.chaomixian.vflow.core.types.basic.VNumber
import com.chaomixian.vflow.core.types.basic.VString
import com.chaomixian.vflow.core.workflow.module.triggers.WifiSignalScanEntry
import com.chaomixian.vflow.core.workflow.module.triggers.WifiSignalState
import com.chaomixian.vflow.core.workflow.module.triggers.WifiSignalTriggerEvaluator
import com.chaomixian.vflow.core.workflow.module.triggers.WifiTriggerModule
import kotlinx.coroutines.delay
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap

class WifiTriggerHandler : ListeningTriggerHandler() {

    private var connectivityManager: ConnectivityManager? = null
    private var networkCallback: ConnectivityManager.NetworkCallback? = null
    private var wifiStateReceiver: BroadcastReceiver? = null
    private var scanResultsReceiver: BroadcastReceiver? = null
    private var preciseScanJob: Job? = null
    private var activeScanRequestedAtMillis: Long = 0L
    private val activeWifiConnections = ConcurrentHashMap<Network, String>()
    private val signalStates = ConcurrentHashMap<String, WifiSignalState>()
    private val signalLastTriggeredAt = ConcurrentHashMap<String, Long>()
    private val signalLastScanAttemptAt = ConcurrentHashMap<String, Long>()

    companion object {
        private const val TAG = "WifiTriggerHandler"
        const val ANY_WIFI_TARGET = "ANY_WIFI"
        private const val PRECISE_SCAN_LOOP_DELAY_MS = 60_000L
        private const val ACTIVE_SCAN_RESULT_WINDOW_MS = 30_000L
    }

    override fun startListening(context: Context) {
        DebugLogger.d(TAG, "启动 Wi-Fi 监听...")
        // 注册网络连接回调
        registerNetworkCallback(context)
        // 注册 Wi-Fi 开关状态广播
        registerWifiStateReceiver(context)
        // 注册扫描结果广播，用于附近 SSID 信号档位变化
        registerScanResultsReceiver(context)
        startPreciseScanLoop(context.applicationContext)
    }

    override fun stopListening(context: Context) {
        DebugLogger.d(TAG, "停止 Wi-Fi 监听...")
        unregisterNetworkCallback()
        unregisterWifiStateReceiver(context)
        unregisterScanResultsReceiver(context)
        preciseScanJob?.cancel()
        preciseScanJob = null
        signalStates.clear()
        signalLastTriggeredAt.clear()
        signalLastScanAttemptAt.clear()
    }

    // --- Network Connection Logic ---

    private fun registerNetworkCallback(context: Context) {
        if (networkCallback != null) return
        connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val networkRequest = NetworkRequest.Builder()
            .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
            .build()

        networkCallback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                super.onAvailable(network)
                triggerScope.launch {
                    val ssid = getWifiSsidWithRetry(context)
                    if (ssid != null) {
                        activeWifiConnections[network] = ssid
                        DebugLogger.d(TAG, "网络已连接: $ssid")
                        findAndExecuteWorkflows(
                            context,
                            WifiTriggerModule.TRIGGER_TYPE_CONNECTION,
                            WifiTriggerModule.CONNECTION_EVENT_CONNECTED,
                            ssid
                        )
                    }
                }
            }
            override fun onLost(network: Network) {
                super.onLost(network)
                activeWifiConnections.remove(network)?.let { lostSsid ->
                    DebugLogger.d(TAG, "网络已断开: $lostSsid")
                    findAndExecuteWorkflows(
                        context,
                        WifiTriggerModule.TRIGGER_TYPE_CONNECTION,
                        WifiTriggerModule.CONNECTION_EVENT_DISCONNECTED,
                        lostSsid
                    )
                }
            }
        }
        connectivityManager?.registerNetworkCallback(networkRequest, networkCallback!!)
    }

    private fun unregisterNetworkCallback() {
        networkCallback?.let {
            try {
                connectivityManager?.unregisterNetworkCallback(it)
            } finally {
                networkCallback = null
                activeWifiConnections.clear()
            }
        }
    }

    // --- Wifi State Logic ---

    private fun registerWifiStateReceiver(context: Context) {
        if (wifiStateReceiver != null) return
        wifiStateReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                if (intent.action == WifiManager.WIFI_STATE_CHANGED_ACTION) {
                    val wifiState = intent.getIntExtra(WifiManager.EXTRA_WIFI_STATE, WifiManager.WIFI_STATE_UNKNOWN)
                    when (wifiState) {
                        WifiManager.WIFI_STATE_ENABLED -> {
                            DebugLogger.d(TAG, "Wi-Fi 已开启")
                            findAndExecuteWorkflows(
                                context,
                                WifiTriggerModule.TRIGGER_TYPE_STATE,
                                WifiTriggerModule.STATE_EVENT_ON,
                                null
                            )
                        }
                        WifiManager.WIFI_STATE_DISABLED -> {
                            DebugLogger.d(TAG, "Wi-Fi 已关闭")
                            findAndExecuteWorkflows(
                                context,
                                WifiTriggerModule.TRIGGER_TYPE_STATE,
                                WifiTriggerModule.STATE_EVENT_OFF,
                                null
                            )
                        }
                    }
                }
            }
        }
        context.registerReceiver(wifiStateReceiver, IntentFilter(WifiManager.WIFI_STATE_CHANGED_ACTION))
    }

    private fun unregisterWifiStateReceiver(context: Context) {
        wifiStateReceiver?.let {
            try {
                context.unregisterReceiver(it)
            } finally {
                wifiStateReceiver = null
            }
        }
    }

    // --- Wifi Signal Scan Logic ---

    private fun registerScanResultsReceiver(context: Context) {
        if (scanResultsReceiver != null) return
        scanResultsReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                if (intent.action == WifiManager.SCAN_RESULTS_AVAILABLE_ACTION) {
                    val source = if (System.currentTimeMillis() - activeScanRequestedAtMillis <= ACTIVE_SCAN_RESULT_WINDOW_MS) {
                        "active_scan"
                    } else {
                        "broadcast"
                    }
                    handleScanResults(context.applicationContext, source)
                }
            }
        }
        context.registerReceiver(scanResultsReceiver, IntentFilter(WifiManager.SCAN_RESULTS_AVAILABLE_ACTION))
    }

    private fun unregisterScanResultsReceiver(context: Context) {
        scanResultsReceiver?.let {
            try {
                context.unregisterReceiver(it)
            } finally {
                scanResultsReceiver = null
            }
        }
    }

    private fun startPreciseScanLoop(context: Context) {
        if (preciseScanJob != null) return
        preciseScanJob = triggerScope.launch {
            while (true) {
                tryPreciseScans(context)
                delay(PRECISE_SCAN_LOOP_DELAY_MS)
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun tryPreciseScans(context: Context) {
        val preciseTriggers = signalTriggers().filter { trigger ->
            (trigger.parameters["signal_mode"] as? String) == WifiTriggerModule.SIGNAL_MODE_PRECISE
        }
        if (preciseTriggers.isEmpty()) return

        val now = System.currentTimeMillis()
        val due = preciseTriggers.any { trigger ->
            val key = signalKey(trigger)
            val intervalMinutes = readNumber(
                trigger.parameters["precise_scan_interval_minutes"],
                WifiTriggerModule.DEFAULT_PRECISE_SCAN_INTERVAL_MINUTES
            ).coerceAtLeast(1.0)
            val intervalMillis = (intervalMinutes * 60_000L).toLong()
            val lastAttempt = signalLastScanAttemptAt[key] ?: 0L
            now - lastAttempt >= intervalMillis
        }
        if (!due) return

        preciseTriggers.forEach { signalLastScanAttemptAt[signalKey(it)] = now }

        val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
        runCatching {
            if (wifiManager.startScan()) {
                activeScanRequestedAtMillis = now
                DebugLogger.d(TAG, "已请求 Wi-Fi 精确扫描")
            } else {
                DebugLogger.w(TAG, "Wi-Fi 精确扫描请求被系统拒绝，等待下一次机会")
            }
        }.onFailure {
            DebugLogger.w(TAG, "Wi-Fi 精确扫描请求失败: ${it.message}")
        }
    }

    @SuppressLint("MissingPermission")
    private fun handleScanResults(context: Context, scanSource: String) {
        triggerScope.launch {
            val triggers = signalTriggers()
            if (triggers.isEmpty()) return@launch

            val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
            val entries = runCatching {
                wifiManager.scanResults.mapNotNull { result ->
                    val ssid = result.SSID?.trim().orEmpty()
                    if (ssid.isBlank()) {
                        null
                    } else {
                        WifiSignalScanEntry(
                            ssid = ssid,
                            bssid = result.BSSID.orEmpty(),
                            rssi = result.level
                        )
                    }
                }
            }.getOrElse {
                DebugLogger.w(TAG, "读取 Wi-Fi 扫描结果失败: ${it.message}")
                return@launch
            }

            triggers.forEach { trigger ->
                val targetSsid = (trigger.parameters["signal_ssid"] as? String)?.trim().orEmpty()
                if (targetSsid.isBlank()) return@forEach

                val key = signalKey(trigger)
                val previousState = signalStates[key]
                val bestEntry = WifiSignalTriggerEvaluator.selectBestEntry(entries, targetSsid)
                val condition = trigger.parameters["signal_condition"] as? String
                    ?: WifiTriggerModule.SIGNAL_CONDITION_ANY_CHANGE
                val threshold = readNumber(trigger.parameters["signal_level_threshold"], 2.0).toInt().coerceIn(0, 4)
                val cooldownSeconds = readNumber(
                    trigger.parameters["signal_cooldown_seconds"],
                    WifiTriggerModule.DEFAULT_SIGNAL_COOLDOWN_SECONDS
                ).toLong().coerceAtLeast(0)
                val mode = trigger.parameters["signal_mode"] as? String ?: WifiTriggerModule.SIGNAL_MODE_PASSIVE
                val lastTriggeredAt = signalLastTriggeredAt[key] ?: 0L
                val now = System.currentTimeMillis()
                val evaluation = WifiSignalTriggerEvaluator.evaluate(
                    previous = previousState,
                    currentEntry = bestEntry,
                    condition = condition,
                    threshold = threshold,
                    cooldownSeconds = cooldownSeconds,
                    lastTriggeredAtMillis = lastTriggeredAt,
                    nowMillis = now
                )

                signalStates[key] = evaluation.current
                if (previousState == null) {
                    DebugLogger.d(TAG, "建立 Wi-Fi 信号基线: $targetSsid level=${evaluation.current.signalLevel}")
                    return@forEach
                }

                if (evaluation.shouldTrigger) {
                    signalLastTriggeredAt[key] = now
                    DebugLogger.i(
                        TAG,
                        "触发工作流 '${trigger.workflowName}'，SSID=$targetSsid level=${evaluation.previous.signalLevel}->${evaluation.current.signalLevel}"
                    )
                    executeTrigger(
                        context,
                        trigger,
                        buildSignalTriggerData(
                            ssid = targetSsid,
                            mode = mode,
                            scanSource = scanSource,
                            evaluation = evaluation
                        )
                    )
                }
            }
        }
    }

    // --- Common Execution Logic ---

    private fun findAndExecuteWorkflows(context: Context, triggerType: String, event: String, ssid: String?) {
        triggerScope.launch {
            val inputsById = WifiTriggerModule().getInputs().associateBy { it.id }
            listeningTriggers.forEach { trigger ->
                val config = trigger.parameters
                val rawTriggerType = config["trigger_type"] as? String ?: WifiTriggerModule.TRIGGER_TYPE_CONNECTION
                val configTriggerType = inputsById["trigger_type"]?.normalizeEnumValue(rawTriggerType) ?: rawTriggerType
                if (configTriggerType != triggerType) return@forEach

                if (triggerType == WifiTriggerModule.TRIGGER_TYPE_CONNECTION) {
                    val rawEvent = config["connection_event"] as? String ?: WifiTriggerModule.CONNECTION_EVENT_CONNECTED
                    val configEvent = inputsById["connection_event"]?.normalizeEnumValue(rawEvent) ?: rawEvent
                    val configTarget = config["network_target"] as? String ?: ANY_WIFI_TARGET
                    val targetMatches = (configTarget == ANY_WIFI_TARGET) || (configTarget.equals(ssid, ignoreCase = true))
                    if (configEvent == event && targetMatches) {
                        DebugLogger.i(TAG, "触发工作流 '${trigger.workflowName}'，事件: $event '$ssid'")
                        val triggerData = VString(ssid ?: "")
                        executeTrigger(context, trigger, triggerData)
                    }
                } else { // Wi-Fi状态
                    val rawEvent = config["state_event"] as? String ?: WifiTriggerModule.STATE_EVENT_ON
                    val configEvent = inputsById["state_event"]?.normalizeEnumValue(rawEvent) ?: rawEvent
                    if (configEvent == event) {
                        DebugLogger.i(TAG, "触发工作流 '${trigger.workflowName}'，事件: Wi-Fi $event")
                        executeTrigger(context, trigger)
                    }
                }
            }
        }
    }

    private fun signalTriggers() = listeningTriggers.filter { trigger ->
        val inputsById = WifiTriggerModule().getInputs().associateBy { it.id }
        val rawTriggerType = trigger.parameters["trigger_type"] as? String ?: WifiTriggerModule.TRIGGER_TYPE_CONNECTION
        val triggerType = inputsById["trigger_type"]?.normalizeEnumValue(rawTriggerType) ?: rawTriggerType
        triggerType == WifiTriggerModule.TRIGGER_TYPE_SIGNAL
    }

    private fun signalKey(trigger: com.chaomixian.vflow.core.workflow.model.TriggerSpec): String {
        val ssid = (trigger.parameters["signal_ssid"] as? String)?.trim().orEmpty().lowercase()
        return "${trigger.triggerId}:$ssid"
    }

    private fun buildSignalTriggerData(
        ssid: String,
        mode: String,
        scanSource: String,
        evaluation: com.chaomixian.vflow.core.workflow.module.triggers.WifiSignalEvaluation
    ): VDictionary {
        return VDictionary(
            mapOf(
                "ssid" to VString(ssid),
                "bssid" to VString(evaluation.current.bssid),
                "rssi" to VNumber(evaluation.current.rssi),
                "signal_level" to VNumber(evaluation.current.signalLevel),
                "previous_signal_level" to VNumber(evaluation.previous.signalLevel),
                "is_visible" to VBoolean(evaluation.current.isVisible),
                "previous_is_visible" to VBoolean(evaluation.previous.isVisible),
                "scan_mode" to VString(mode),
                "scan_source" to VString(scanSource)
            )
        )
    }

    private fun readNumber(value: Any?, defaultValue: Double): Double {
        return when (value) {
            is Number -> value.toDouble()
            is String -> value.toDoubleOrNull() ?: defaultValue
            else -> defaultValue
        }
    }

    private suspend fun getWifiSsidWithRetry(context: Context, retries: Int = 3, delayMs: Long = 200): String? {
        val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
        for (i in 1..retries) {
            val ssid = wifiManager.connectionInfo?.ssid?.trim('"')
            if (!ssid.isNullOrEmpty() && ssid != "<unknown ssid>") {
                return ssid
            }
            delay(delayMs)
        }
        return null
    }
}
