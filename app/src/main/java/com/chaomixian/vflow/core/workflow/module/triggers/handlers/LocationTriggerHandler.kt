// 文件: main/java/com/chaomixian/vflow/core/workflow/module/triggers/handlers/LocationTriggerHandler.kt
// 描述: 位置触发器处理器，实现智能位置监听和地理围栏检测
package com.chaomixian.vflow.core.workflow.module.triggers.handlers

import android.content.Context
import android.content.SharedPreferences
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import com.chaomixian.vflow.core.logging.DebugLogger
import com.chaomixian.vflow.core.logging.LocationTriggerLogManager
import com.chaomixian.vflow.core.workflow.model.TriggerSpec
import com.chaomixian.vflow.core.workflow.module.triggers.LocationTriggerData
import com.chaomixian.vflow.core.workflow.module.triggers.LocationTriggerModule
import com.chaomixian.vflow.core.workflow.module.triggers.LocationTriggerPreferences
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class LocationTriggerHandler : ListeningTriggerHandler() {

    private lateinit var locationManager: LocationManager
    private lateinit var stateStore: GeofenceStateStore
    private var currentLocationListener: LocationListener? = null
    private var coarseCheckListener: LocationListener? = null
    private var scheduledCoarseCheckJob: Job? = null
    private var currentStrategy: LocationTriggerSchedulePolicy.ProviderStrategy =
        LocationTriggerSchedulePolicy.ProviderStrategy.PASSIVE

    // 位置去重和防抖
    private var lastProcessedLocation: Location? = null
    private var lastProcessTime: Long = 0
    private var lastStrategySwitchTime: Long = 0

    companion object {
        private const val TAG = "LocationTriggerHandler"
        private const val MIN_DISTANCE_UPDATE_PASSIVE = 0f
        private const val MIN_TIME_UPDATE_PASSIVE = 0L
        private const val MIN_DISTANCE_UPDATE_NETWORK = 200f
        private const val MIN_DISTANCE_UPDATE_GPS = 50f

        // 位置去重参数
        private const val MIN_LOCATION_CHANGE = 5f // 最小位置变化（米）- 降低门槛
        private const val MIN_UPDATE_INTERVAL = 1000L // 最小更新间隔（毫秒）- 降低门槛
        private const val MIN_STRATEGY_SWITCH_INTERVAL = 10000L // 最小策略切换间隔（毫秒）
    }

    override fun startListening(context: Context) {
        logDebug("启动位置监听")
        locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        stateStore = GeofenceStateStore(context)
        // 初始使用被动监听
        switchToPassiveListening(context)
    }

    override fun stopListening(context: Context) {
        logDebug("停止位置监听")
        scheduledCoarseCheckJob?.cancel()
        scheduledCoarseCheckJob = null
        removeCoarseCheckListener()
        clearContinuousLocationListener()
    }

    private fun clearContinuousLocationListener() {
        currentLocationListener?.let {
            try {
                locationManager.removeUpdates(it)
            } catch (e: Exception) {
                logError("移除位置监听失败", e)
            }
        }
        currentLocationListener = null
    }

    private fun removeCoarseCheckListener() {
        coarseCheckListener?.let {
            try {
                locationManager.removeUpdates(it)
            } catch (e: Exception) {
                logError("移除粗定位监听失败", e)
            }
        }
        coarseCheckListener = null
    }

    /**
     * 切换到被动监听模式（最省电）
     */
    private fun switchToPassiveListening(context: Context) {
        if (
            currentStrategy == LocationTriggerSchedulePolicy.ProviderStrategy.PASSIVE &&
            currentLocationListener != null
        ) return

        logDebug("切换到被动监听模式")
        clearContinuousLocationListener()
        currentStrategy = LocationTriggerSchedulePolicy.ProviderStrategy.PASSIVE

        currentLocationListener = object : LocationListener {
            override fun onLocationChanged(location: Location) {
                handleLocationUpdate(context, location)
            }

            override fun onProviderEnabled(provider: String) {
                logDebug("位置提供者已启用: $provider")
            }

            override fun onProviderDisabled(provider: String) {
                logWarning("位置提供者已禁用: $provider")
            }

            @Deprecated("Deprecated in Android API")
            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {
            }
        }

        try {
            // 被动定位：复用其他应用请求的位置更新，几乎不耗电
            // 必须在主线程调用 requestLocationUpdates
            Handler(Looper.getMainLooper()).post {
                try {
                    locationManager.requestLocationUpdates(
                        LocationManager.PASSIVE_PROVIDER,
                        MIN_TIME_UPDATE_PASSIVE,
                        MIN_DISTANCE_UPDATE_PASSIVE,
                        currentLocationListener!!
                    )
                    logInfo("被动监听已启动")
                } catch (e: Exception) {
                    logError("启动被动监听失败", e)
                }
            }
        } catch (e: SecurityException) {
            logError("缺少位置权限", e)
        } catch (e: Exception) {
            logError("启动被动监听失败", e)
        }
    }

    /**
     * 切换到网络定位模式（中等耗电）
     */
    private fun switchToNetworkListening(context: Context, intervalMillis: Long) {
        if (
            currentStrategy == LocationTriggerSchedulePolicy.ProviderStrategy.NETWORK &&
            currentLocationListener != null
        ) return

        logDebug("切换到网络定位模式")
        clearContinuousLocationListener()
        currentStrategy = LocationTriggerSchedulePolicy.ProviderStrategy.NETWORK

        currentLocationListener = object : LocationListener {
            override fun onLocationChanged(location: Location) {
                handleLocationUpdate(context, location)
            }

            override fun onProviderEnabled(provider: String) {
                logDebug("网络定位已启用")
            }

            override fun onProviderDisabled(provider: String) {
                logWarning("网络定位已禁用")
            }

            @Deprecated("Deprecated in Android API")
            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {
            }
        }

        try {
            if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
                // 必须在主线程调用 requestLocationUpdates
                Handler(Looper.getMainLooper()).post {
                    try {
                        locationManager.requestLocationUpdates(
                            LocationManager.NETWORK_PROVIDER,
                            intervalMillis,
                            MIN_DISTANCE_UPDATE_NETWORK,
                            currentLocationListener!!
                        )
                        logInfo("网络定位监听已启动（${intervalMillis / 60_000L}分钟或200米）")
                    } catch (e: Exception) {
                        logError("启动网络定位失败", e)
                    }
                }
            } else {
                logWarning("网络定位不可用，回退到被动监听")
                switchToPassiveListening(context)
            }
        } catch (e: SecurityException) {
            logError("缺少位置权限", e)
        } catch (e: Exception) {
            logError("启动网络定位失败", e)
        }
    }

    /**
     * 切换到 GPS 精确定位模式（高耗电）
     */
    private fun switchToGPSListening(context: Context, intervalMillis: Long) {
        if (
            currentStrategy == LocationTriggerSchedulePolicy.ProviderStrategy.GPS &&
            currentLocationListener != null
        ) return

        logDebug("切换到 GPS 精确定位模式")
        clearContinuousLocationListener()
        currentStrategy = LocationTriggerSchedulePolicy.ProviderStrategy.GPS

        currentLocationListener = object : LocationListener {
            override fun onLocationChanged(location: Location) {
                handleLocationUpdate(context, location)
            }

            override fun onProviderEnabled(provider: String) {
                logDebug("GPS 已启用")
            }

            override fun onProviderDisabled(provider: String) {
                logWarning("GPS 已禁用")
            }

            @Deprecated("Deprecated in Android API")
            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {
            }
        }

        try {
            if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                // 必须在主线程调用 requestLocationUpdates
                Handler(Looper.getMainLooper()).post {
                    try {
                        locationManager.requestLocationUpdates(
                            LocationManager.GPS_PROVIDER,
                            intervalMillis,
                            MIN_DISTANCE_UPDATE_GPS,
                            currentLocationListener!!
                        )
                        logInfo("GPS 监听已启动（${intervalMillis / 60_000L}分钟或50米）")
                    } catch (e: Exception) {
                        logError("启动 GPS 失败", e)
                    }
                }
            } else {
                logWarning("GPS 不可用，回退到网络定位")
                switchToNetworkListening(context, intervalMillis)
            }
        } catch (e: SecurityException) {
            logError("缺少位置权限", e)
        } catch (e: Exception) {
            logError("启动 GPS 失败", e)
        }
    }

    /**
     * 处理位置更新
     */
    private fun handleLocationUpdate(context: Context, location: Location) {
        val currentTime = System.currentTimeMillis()

        logDebug("收到位置更新: ${formatLocation(location)}")

        // 位置去重：如果位置变化很小且时间间隔很短，忽略
        if (shouldIgnoreLocationUpdate(location, currentTime)) {
            return
        }

        logInfo("处理位置更新: ${formatLocation(location)}")

        // 更新最后处理的位置和时间
        lastProcessedLocation = location
        lastProcessTime = currentTime

        triggerScope.launch {
            // 1. 计算距离所有围栏的最小距离
            val minDistance = findMinimumDistanceToAnyFence(location)
            logDebug("最近围栏边缘距离: ${formatMeters(minDistance)}")

            // 2. 根据距离动态调整定位策略（带防抖）
            adjustLocationStrategy(context, minDistance, currentTime)

            // 3. 检查所有围栏的进入/离开事件
            checkGeofenceEvents(context, location)
        }
    }

    /**
     * 判断是否应该忽略此次位置更新（去重逻辑）
     */
    private fun shouldIgnoreLocationUpdate(location: Location, currentTime: Long): Boolean {
        // 第一次接收位置，永远不忽略
        if (lastProcessedLocation == null) {
            logDebug("首次接收位置更新，不进行去重检查")
            return false
        }

        // 检查时间间隔
        val timeSinceLastUpdate = currentTime - lastProcessTime
        if (timeSinceLastUpdate < MIN_UPDATE_INTERVAL) {
            logDebug("忽略位置更新：时间间隔太短 (${timeSinceLastUpdate}ms < ${MIN_UPDATE_INTERVAL}ms)")
            return true
        }

        // 检查位置变化
        val distance = lastProcessedLocation!!.distanceTo(location)
        if (distance < MIN_LOCATION_CHANGE) {
            logDebug("忽略位置更新：位置变化太小 (${formatMeters(distance.toDouble())} < ${MIN_LOCATION_CHANGE.toInt()}m)")
            return true
        }

        logDebug("位置更新通过去重检查：时间间隔=${timeSinceLastUpdate}ms, 位置变化=${formatMeters(distance.toDouble())}")
        return false
    }

    /**
     * 计算当前位置到所有围栏的最小距离
     */
    private fun findMinimumDistanceToAnyFence(location: Location): Double {
        var minDistance = Double.MAX_VALUE

        listeningTriggers.forEach { trigger ->
            val config = trigger.parameters
            val fenceLat = config["latitude"] as? Double ?: return@forEach
            val fenceLon = config["longitude"] as? Double ?: return@forEach
            val fenceRadius = config["radius"] as? Double ?: return@forEach

            val distance = calculateDistance(
                location.latitude, location.longitude,
                fenceLat, fenceLon
            )

            // 计算距离围栏边缘的距离
            val distanceToEdge = distance - fenceRadius
            if (distanceToEdge < minDistance) {
                minDistance = distanceToEdge
            }
        }

        return minDistance
    }

    /**
     * 根据距离动态调整定位策略（带防抖）
     */
    private fun adjustLocationStrategy(context: Context, minDistance: Double, currentTime: Long) {
        val mode = when (LocationTriggerPreferences.getStrategyMode(context)) {
            LocationTriggerPreferences.MODE_ACCURATE -> LocationTriggerSchedulePolicy.Mode.ACCURATE
            else -> LocationTriggerSchedulePolicy.Mode.POWER_SAVING
        }
        val fixedIntervalMillis = LocationTriggerPreferences.getIntervalMillis(context)
        val decision = LocationTriggerSchedulePolicy.decide(
            mode = mode,
            distanceToNearestFenceEdgeMeters = minDistance,
            fixedIntervalMillis = fixedIntervalMillis
        )
        val newStrategy = decision.strategy
        logDebug(
            "策略决策: 模式=$mode, 最近围栏=${formatMeters(minDistance)}, " +
                    "策略=$newStrategy, 粗定位延迟=${decision.coarseCheckDelayMillis?.let { "${it / 60_000L}分钟" } ?: "无"}"
        )

        if (newStrategy != currentStrategy) {
            val timeSinceLastSwitch = currentTime - lastStrategySwitchTime

            if (timeSinceLastSwitch < MIN_STRATEGY_SWITCH_INTERVAL) {
                logDebug("策略切换防抖：距离上次切换仅 ${timeSinceLastSwitch}ms，保持当前策略 ${currentStrategy}")
                return
            }

            logInfo("切换定位策略: ${currentStrategy} -> ${newStrategy} (最近围栏: ${formatMeters(minDistance)})")
            lastStrategySwitchTime = currentTime

            when (newStrategy) {
                LocationTriggerSchedulePolicy.ProviderStrategy.PASSIVE -> switchToPassiveListening(context)
                LocationTriggerSchedulePolicy.ProviderStrategy.NETWORK -> {
                    scheduledCoarseCheckJob?.cancel()
                    scheduledCoarseCheckJob = null
                    switchToNetworkListening(context, decision.activeIntervalMillis ?: fixedIntervalMillis)
                }
                LocationTriggerSchedulePolicy.ProviderStrategy.GPS -> {
                    scheduledCoarseCheckJob?.cancel()
                    scheduledCoarseCheckJob = null
                    switchToGPSListening(context, decision.activeIntervalMillis ?: fixedIntervalMillis)
                }
            }
        }

        if (newStrategy == LocationTriggerSchedulePolicy.ProviderStrategy.PASSIVE) {
            decision.coarseCheckDelayMillis?.let { scheduleCoarseLocationCheck(context, it) }
        }
    }

    private fun scheduleCoarseLocationCheck(context: Context, delayMillis: Long) {
        scheduledCoarseCheckJob?.cancel()
        scheduledCoarseCheckJob = triggerScope.launch {
            delay(delayMillis)
            requestCoarseLocationOnce(context)
        }
        logInfo("已安排 ${delayMillis / 60_000L} 分钟后的网络粗定位检查")
    }

    private fun requestCoarseLocationOnce(context: Context) {
        if (!locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
            logWarning("网络定位不可用，跳过本次粗定位检查")
            return
        }

        removeCoarseCheckListener()
        val listener = object : LocationListener {
            override fun onLocationChanged(location: Location) {
                removeCoarseCheckListener()
                handleLocationUpdate(context, location)
            }

            override fun onProviderEnabled(provider: String) {
                logDebug("网络定位已启用")
            }

            override fun onProviderDisabled(provider: String) {
                logWarning("网络定位已禁用")
            }

            @Deprecated("Deprecated in Android API")
            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {
            }
        }
        coarseCheckListener = listener

        Handler(Looper.getMainLooper()).post {
            try {
                locationManager.requestLocationUpdates(
                    LocationManager.NETWORK_PROVIDER,
                    0L,
                    0f,
                    listener
                )
                logInfo("已请求一次网络粗定位")
            } catch (e: SecurityException) {
                logError("缺少位置权限", e)
                removeCoarseCheckListener()
            } catch (e: Exception) {
                logError("请求网络粗定位失败", e)
                removeCoarseCheckListener()
            }
        }
    }

    /**
     * 检查所有围栏的进入/离开事件
     */
    private suspend fun checkGeofenceEvents(context: Context, location: Location) {
        val eventInput = LocationTriggerModule().getInputs().first { it.id == "event" }
        listeningTriggers.forEach { trigger ->
            val config = trigger.parameters
            val fenceLat = config["latitude"] as? Double ?: return@forEach
            val fenceLon = config["longitude"] as? Double ?: return@forEach
            val fenceRadius = config["radius"] as? Double ?: return@forEach
            val configEvent = eventInput.normalizeEnumValueOrNull(config["event"] as? String) ?: return@forEach

            // 计算当前位置到围栏中心的距离
            val distance = calculateDistance(
                location.latitude, location.longitude,
                fenceLat, fenceLon
            )

            // 判断是否在围栏内
            val isInFence = distance <= fenceRadius

            // 获取上次的状态
            val fenceId = generateFenceId(trigger.triggerId, fenceLat, fenceLon, fenceRadius)
            val wasInFence = stateStore.isInFence(fenceId)
            logDebug(
                "检查围栏 '${trigger.workflowName}': 距中心=${formatMeters(distance)}, " +
                        "半径=${formatMeters(fenceRadius)}, 当前=${if (isInFence) "围栏内" else "围栏外"}, " +
                        "上次=${if (wasInFence) "围栏内" else "围栏外"}"
            )

            // 检查进入事件
            if (!wasInFence && isInFence) {
                stateStore.setInFence(fenceId, true)

                if (configEvent == LocationTriggerModule.EVENT_ENTER) {
                    logInfo("触发工作流 '${trigger.workflowName}'：进入围栏")
                    executeWorkflow(context, trigger, location)
                }
            }
            // 检查离开事件
            else if (wasInFence && !isInFence) {
                stateStore.setInFence(fenceId, false)

                if (configEvent == LocationTriggerModule.EVENT_EXIT) {
                    logInfo("触发工作流 '${trigger.workflowName}'：离开围栏")
                    executeWorkflow(context, trigger, location)
                }
            }
        }
    }

    /**
     * 执行工作流
     */
    private fun executeWorkflow(context: Context, trigger: TriggerSpec, location: Location) {
        val triggerData = LocationTriggerData(
            latitude = location.latitude,
            longitude = location.longitude,
            accuracy = location.accuracy
        )
        executeTrigger(context, trigger, triggerData)
    }

    /**
     * 计算两点之间的距离（单位：米）
     * 使用 Haversine 公式
     */
    private fun calculateDistance(
        lat1: Double, lon1: Double,
        lat2: Double, lon2: Double
    ): Double {
        val R = 6371000.0 // 地球半径（米）
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2)
        val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))
        return R * c
    }

    /**
     * 生成围栏唯一标识
     */
    private fun generateFenceId(triggerId: String, lat: Double, lon: Double, radius: Double): String {
        return "${triggerId}_${(lat * 10000).toInt()}_${(lon * 10000).toInt()}_${radius.toInt()}"
    }

    private fun logDebug(message: String) {
        DebugLogger.d(TAG, message)
        LocationTriggerLogManager.d(message)
    }

    private fun logInfo(message: String) {
        DebugLogger.i(TAG, message)
        LocationTriggerLogManager.i(message)
    }

    private fun logWarning(message: String) {
        DebugLogger.w(TAG, message)
        LocationTriggerLogManager.w(message)
    }

    private fun logError(message: String, throwable: Throwable) {
        DebugLogger.e(TAG, message, throwable)
        LocationTriggerLogManager.e("$message: ${throwable.localizedMessage ?: throwable.javaClass.simpleName}")
    }

    private fun formatLocation(location: Location): String {
        return String.format(
            Locale.US,
            "纬度 %.6f，经度 %.6f，精度 %.1fm，Provider: %s",
            location.latitude,
            location.longitude,
            location.accuracy,
            location.provider ?: "unknown",
        )
    }

    private fun formatMeters(value: Double): String {
        if (value == Double.MAX_VALUE) return "无可用围栏"
        return String.format(Locale.US, "%.1fm", value)
    }

    /**
     * 地理围栏状态存储
     */
    private class GeofenceStateStore(context: Context) {
        private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences(
            "location_trigger_geofence_states",
            Context.MODE_PRIVATE
        )

        fun isInFence(fenceId: String): Boolean {
            return prefs.getBoolean(fenceId, false)
        }

        fun setInFence(fenceId: String, inFence: Boolean) {
            prefs.edit().putBoolean(fenceId, inFence).apply()
        }
    }
}
