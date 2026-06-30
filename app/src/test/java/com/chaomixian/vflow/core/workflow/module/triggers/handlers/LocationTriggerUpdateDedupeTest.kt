package com.chaomixian.vflow.core.workflow.module.triggers.handlers

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocationTriggerUpdateDedupeTest {

    @Test
    fun `stores processed locations as immutable snapshots`() {
        val dedupe = LocationTriggerUpdateDedupe(
            minIntervalMillis = 1_000L,
            minDistanceMeters = 5.0
        )
        val mutableLocation = MutableLocation(
            latitude = 25.770870,
            longitude = 119.606243
        )

        dedupe.markProcessed(
            snapshot = mutableLocation.toSnapshot(),
            processedAtMillis = 0L
        )
        mutableLocation.latitude = 26.061577
        mutableLocation.longitude = 119.285708

        val decision = dedupe.evaluate(
            snapshot = mutableLocation.toSnapshot(),
            currentTimeMillis = 60_000L
        )

        assertFalse(decision.skipActiveProcessing)
        assertTrue(decision.distanceMeters!! > 1_000.0)
    }

    @Test
    fun `keeps geofence checks enabled when active processing is skipped`() {
        val dedupe = LocationTriggerUpdateDedupe(
            minIntervalMillis = 1_000L,
            minDistanceMeters = 5.0
        )
        val snapshot = LocationTriggerSnapshot(
            latitude = 25.770870,
            longitude = 119.606243
        )

        dedupe.markProcessed(snapshot, processedAtMillis = 0L)
        val decision = dedupe.evaluate(
            snapshot = snapshot,
            currentTimeMillis = 60_000L
        )

        assertTrue(decision.skipActiveProcessing)
        assertTrue(decision.shouldCheckGeofences)
    }

    private data class MutableLocation(
        var latitude: Double,
        var longitude: Double
    ) {
        fun toSnapshot(): LocationTriggerSnapshot {
            return LocationTriggerSnapshot(latitude = latitude, longitude = longitude)
        }
    }
}
