package com.chaomixian.vflow.core.workflow.module.triggers.handlers

import kotlin.math.abs

object LocationTriggerSchedulePolicy {
    private const val AVERAGE_SPEED_METERS_PER_MILLISECOND = 80_000.0 / 3_600_000.0
    private const val MIN_COARSE_CHECK_DELAY_MILLIS = 3 * 60_000L
    private const val MAX_COARSE_CHECK_DELAY_MILLIS = 30 * 60_000L
    private const val GPS_WINDOW_DISTANCE_METERS = 500.0
    private const val POWER_SAVING_GPS_INTERVAL_MILLIS = 60_000L

    enum class Mode {
        POWER_SAVING,
        ACCURATE
    }

    enum class ProviderStrategy {
        PASSIVE,
        NETWORK,
        GPS
    }

    data class Decision(
        val strategy: ProviderStrategy,
        val activeIntervalMillis: Long? = null,
        val coarseCheckDelayMillis: Long? = null
    )

    fun decide(
        mode: Mode,
        distanceToNearestFenceEdgeMeters: Double,
        fixedIntervalMillis: Long
    ): Decision {
        return when (mode) {
            Mode.ACCURATE -> decideAccurate(distanceToNearestFenceEdgeMeters, fixedIntervalMillis)
            Mode.POWER_SAVING -> decidePowerSaving(distanceToNearestFenceEdgeMeters)
        }
    }

    private fun decideAccurate(
        distanceToNearestFenceEdgeMeters: Double,
        fixedIntervalMillis: Long
    ): Decision {
        val strategy = if (abs(distanceToNearestFenceEdgeMeters) <= GPS_WINDOW_DISTANCE_METERS) {
            ProviderStrategy.GPS
        } else {
            ProviderStrategy.NETWORK
        }
        return Decision(
            strategy = strategy,
            activeIntervalMillis = fixedIntervalMillis
        )
    }

    private fun decidePowerSaving(distanceToNearestFenceEdgeMeters: Double): Decision {
        if (distanceToNearestFenceEdgeMeters < 0.0) {
            return Decision(
                strategy = ProviderStrategy.PASSIVE,
                coarseCheckDelayMillis = MAX_COARSE_CHECK_DELAY_MILLIS
            )
        }

        if (distanceToNearestFenceEdgeMeters <= GPS_WINDOW_DISTANCE_METERS) {
            return Decision(
                strategy = ProviderStrategy.GPS,
                activeIntervalMillis = POWER_SAVING_GPS_INTERVAL_MILLIS
            )
        }

        val estimatedDelay = (
            distanceToNearestFenceEdgeMeters / AVERAGE_SPEED_METERS_PER_MILLISECOND
        ).toLong()
        return Decision(
            strategy = ProviderStrategy.PASSIVE,
            coarseCheckDelayMillis = estimatedDelay.coerceIn(
                MIN_COARSE_CHECK_DELAY_MILLIS,
                MAX_COARSE_CHECK_DELAY_MILLIS
            )
        )
    }
}
