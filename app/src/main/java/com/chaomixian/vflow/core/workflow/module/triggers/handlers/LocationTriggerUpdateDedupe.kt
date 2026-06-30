package com.chaomixian.vflow.core.workflow.module.triggers.handlers

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

internal data class LocationTriggerSnapshot(
    val latitude: Double,
    val longitude: Double
)

internal enum class LocationTriggerSkipReason {
    TOO_SOON,
    TOO_CLOSE
}

internal data class LocationTriggerUpdateDecision(
    val skipActiveProcessing: Boolean,
    val shouldCheckGeofences: Boolean,
    val isFirstUpdate: Boolean = false,
    val elapsedMillis: Long? = null,
    val distanceMeters: Double? = null,
    val skipReason: LocationTriggerSkipReason? = null
)

internal class LocationTriggerUpdateDedupe(
    private val minIntervalMillis: Long,
    private val minDistanceMeters: Double
) {
    private var lastProcessedSnapshot: LocationTriggerSnapshot? = null
    private var lastProcessTimeMillis: Long = 0L

    fun evaluate(
        snapshot: LocationTriggerSnapshot,
        currentTimeMillis: Long
    ): LocationTriggerUpdateDecision {
        val previous = lastProcessedSnapshot ?: return LocationTriggerUpdateDecision(
            skipActiveProcessing = false,
            shouldCheckGeofences = true,
            isFirstUpdate = true
        )

        val elapsedMillis = currentTimeMillis - lastProcessTimeMillis
        if (elapsedMillis < minIntervalMillis) {
            return LocationTriggerUpdateDecision(
                skipActiveProcessing = true,
                shouldCheckGeofences = true,
                elapsedMillis = elapsedMillis,
                skipReason = LocationTriggerSkipReason.TOO_SOON
            )
        }

        val distanceMeters = calculateDistanceMeters(previous, snapshot)
        if (distanceMeters < minDistanceMeters) {
            return LocationTriggerUpdateDecision(
                skipActiveProcessing = true,
                shouldCheckGeofences = true,
                elapsedMillis = elapsedMillis,
                distanceMeters = distanceMeters,
                skipReason = LocationTriggerSkipReason.TOO_CLOSE
            )
        }

        return LocationTriggerUpdateDecision(
            skipActiveProcessing = false,
            shouldCheckGeofences = true,
            elapsedMillis = elapsedMillis,
            distanceMeters = distanceMeters
        )
    }

    fun markProcessed(
        snapshot: LocationTriggerSnapshot,
        processedAtMillis: Long
    ) {
        lastProcessedSnapshot = snapshot.copy()
        lastProcessTimeMillis = processedAtMillis
    }

    private fun calculateDistanceMeters(
        from: LocationTriggerSnapshot,
        to: LocationTriggerSnapshot
    ): Double {
        val earthRadiusMeters = 6371000.0
        val dLat = Math.toRadians(to.latitude - from.latitude)
        val dLon = Math.toRadians(to.longitude - from.longitude)
        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(from.latitude)) * cos(Math.toRadians(to.latitude)) *
            sin(dLon / 2) * sin(dLon / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return earthRadiusMeters * c
    }
}
