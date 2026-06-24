package com.chaomixian.vflow.core.workflow.module.triggers

import android.content.Context
import android.location.Location
import com.amap.api.location.AMapLocation
import com.amap.api.location.AMapLocationClient
import com.amap.api.location.AMapLocationClientOption

class AmapLocationProvider(context: Context) {
    private val appContext = context.applicationContext
    private var continuousClient: AMapLocationClient? = null
    private var onceClient: AMapLocationClient? = null

    fun startContinuous(
        mode: Mode,
        intervalMillis: Long,
        onLocation: (Location) -> Unit,
        onError: (String) -> Unit
    ) {
        stopContinuous()
        val client = createClient(onError) ?: return
        val option = AMapLocationClientOption()
            .setLocationMode(mode.toAmapMode())
            .setInterval(intervalMillis.coerceAtLeast(MIN_INTERVAL_MILLIS))
            .setOnceLocation(false)
            .setNeedAddress(false)
            .setLocationCacheEnable(true)
        client.setLocationOption(option)
        client.setLocationListener { location ->
            if (location.isSuccess()) {
                onLocation(location)
            } else {
                onError(location.errorSummary())
            }
        }
        continuousClient = client
        client.startLocation()
    }

    fun requestOnce(
        mode: Mode,
        onLocation: (Location) -> Unit,
        onError: (String) -> Unit
    ) {
        stopOnce()
        val client = createClient(onError) ?: return
        val option = AMapLocationClientOption()
            .setLocationMode(mode.toAmapMode())
            .setOnceLocation(true)
            .setOnceLocationLatest(true)
            .setNeedAddress(false)
            .setLocationCacheEnable(true)
        client.setLocationOption(option)
        client.setLocationListener { location ->
            stopOnce()
            if (location.isSuccess()) {
                onLocation(location)
            } else {
                onError(location.errorSummary())
            }
        }
        onceClient = client
        client.startLocation()
    }

    fun stopContinuous() {
        continuousClient?.run {
            stopLocation()
            onDestroy()
        }
        continuousClient = null
    }

    fun stopOnce() {
        onceClient?.run {
            stopLocation()
            onDestroy()
        }
        onceClient = null
    }

    fun stopAll() {
        stopOnce()
        stopContinuous()
    }

    private fun createClient(onError: (String) -> Unit): AMapLocationClient? {
        return runCatching {
            AMapLocationClient.updatePrivacyShow(appContext, true, true)
            AMapLocationClient.updatePrivacyAgree(appContext, true)
            AmapApiKeyPreferences.getApiKey(appContext).takeIf { it.isNotBlank() }?.let {
                AMapLocationClient.setApiKey(it)
            }
            AMapLocationClient(appContext)
        }.getOrElse {
            onError(it.localizedMessage ?: it.javaClass.simpleName)
            null
        }
    }

    enum class Mode {
        POWER_SAVING,
        BALANCED,
        HIGH_ACCURACY
    }

    private fun Mode.toAmapMode(): AMapLocationClientOption.AMapLocationMode {
        return when (this) {
            Mode.POWER_SAVING -> AMapLocationClientOption.AMapLocationMode.Battery_Saving
            Mode.BALANCED -> AMapLocationClientOption.AMapLocationMode.Hight_Accuracy
            Mode.HIGH_ACCURACY -> AMapLocationClientOption.AMapLocationMode.Device_Sensors
        }
    }

    private fun AMapLocation?.isSuccess(): Boolean {
        return this != null && errorCode == AMapLocation.LOCATION_SUCCESS
    }

    private fun AMapLocation?.errorSummary(): String {
        if (this == null) return "高德定位未返回位置"
        val info = errorInfo?.takeIf { it.isNotBlank() } ?: "未知错误"
        val detail = locationDetail?.takeIf { it.isNotBlank() }
        return if (detail == null) {
            "高德定位失败($errorCode): $info"
        } else {
            "高德定位失败($errorCode): $info, $detail"
        }
    }

    companion object {
        private const val MIN_INTERVAL_MILLIS = 1_000L
    }
}
