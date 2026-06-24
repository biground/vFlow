package com.chaomixian.vflow.core.workflow.module.triggers

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LocationTriggerConfigResolverTest {

    @Test
    fun resolvesSnapshotNumbersFromMixedTypes() {
        val result = LocationTriggerConfigResolver.resolve(
            parameters = mapOf(
                "latitude" to "39.9042",
                "longitude" to 116.4074f,
                "radius" to 500
            ),
            fenceLookup = { null }
        )

        assertTrue(result is LocationTriggerFenceResolution.Valid)
        val valid = result as LocationTriggerFenceResolution.Valid
        assertEquals(39.9042, valid.fence.latitude, 0.000001)
        assertEquals(116.4074, valid.fence.longitude, 0.0001)
        assertEquals(500.0, valid.fence.radiusMeters, 0.000001)
    }

    @Test
    fun resolvesFenceIdBeforeSnapshot() {
        val result = LocationTriggerConfigResolver.resolve(
            parameters = mapOf(
                "fence_id" to "home",
                "latitude" to 1.0,
                "longitude" to 2.0,
                "radius" to 100.0
            ),
            fenceLookup = { id ->
                if (id == "home") {
                    LocationFence(
                        id = "home",
                        name = "家",
                        latitude = 39.9,
                        longitude = 116.4,
                        radiusMeters = 300.0
                    )
                } else {
                    null
                }
            }
        )

        assertTrue(result is LocationTriggerFenceResolution.Valid)
        val valid = result as LocationTriggerFenceResolution.Valid
        assertEquals("home", valid.fence.id)
        assertEquals("家", valid.fence.name)
        assertEquals(39.9, valid.fence.latitude, 0.000001)
        assertEquals(300.0, valid.fence.radiusMeters, 0.000001)
    }

    @Test
    fun fallsBackToSnapshotWhenFenceIdIsMissing() {
        val result = LocationTriggerConfigResolver.resolve(
            parameters = mapOf(
                "fence_id" to "deleted",
                "latitude" to 39.9042,
                "longitude" to 116.4074,
                "radius" to 500.0,
                "location_name" to "旧围栏"
            ),
            fenceLookup = { null }
        )

        assertTrue(result is LocationTriggerFenceResolution.Valid)
        val valid = result as LocationTriggerFenceResolution.Valid
        assertEquals("旧围栏", valid.fence.name)
        assertEquals(LocationTriggerFenceResolution.Source.SNAPSHOT_FALLBACK, valid.source)
        assertEquals("deleted", valid.missingFenceId)
    }

    @Test
    fun rejectsInvalidSnapshot() {
        val result = LocationTriggerConfigResolver.resolve(
            parameters = mapOf(
                "latitude" to 91.0,
                "longitude" to 116.4074,
                "radius" to 500.0
            ),
            fenceLookup = { null }
        )

        assertTrue(result is LocationTriggerFenceResolution.Invalid)
    }
}
