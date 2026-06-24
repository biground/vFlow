package com.chaomixian.vflow.core.workflow.module.triggers

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LocationFenceStoreTest {

    @Test
    fun normalizesFenceNameAndRadius() {
        val fence = LocationFenceStore.normalizeFence(
            LocationFence(
                id = "home",
                name = "  家  ",
                latitude = 39.9042,
                longitude = 116.4074,
                radiusMeters = -10.0
            ),
            now = 100L
        )

        assertEquals("家", fence.name)
        assertEquals(LocationFenceStore.DEFAULT_RADIUS_METERS, fence.radiusMeters, 0.000001)
        assertEquals(100L, fence.updatedAt)
    }

    @Test
    fun upsertsSnapshotAsNewFenceWhenNoMatchExists() {
        val result = LocationFenceStore.upsertSnapshot(
            fences = emptyList(),
            snapshot = ResolvedLocationFence(
                id = null,
                name = "公司",
                latitude = 31.2304,
                longitude = 121.4737,
                radiusMeters = 400.0
            ),
            now = 200L
        )

        assertEquals(1, result.fences.size)
        assertEquals(result.fences.first().id, result.selectedFenceId)
        assertEquals("公司", result.fences.first().name)
        assertEquals(200L, result.fences.first().createdAt)
    }

    @Test
    fun upsertsSnapshotIntoExistingFenceById() {
        val existing = LocationFence(
            id = "office",
            name = "旧公司",
            latitude = 31.0,
            longitude = 121.0,
            radiusMeters = 300.0,
            createdAt = 100L,
            updatedAt = 100L
        )

        val result = LocationFenceStore.upsertSnapshot(
            fences = listOf(existing),
            snapshot = ResolvedLocationFence(
                id = "office",
                name = "新公司",
                latitude = 31.2304,
                longitude = 121.4737,
                radiusMeters = 500.0
            ),
            now = 300L
        )

        assertEquals(1, result.fences.size)
        assertEquals("office", result.selectedFenceId)
        assertEquals("新公司", result.fences.first().name)
        assertEquals(31.2304, result.fences.first().latitude, 0.000001)
        assertEquals(121.4737, result.fences.first().longitude, 0.000001)
        assertEquals(500.0, result.fences.first().radiusMeters, 0.000001)
        assertEquals(100L, result.fences.first().createdAt)
        assertEquals(300L, result.fences.first().updatedAt)
    }

    @Test
    fun deletesFenceById() {
        val fences = listOf(
            LocationFence("home", "家", 39.9, 116.4, 500.0),
            LocationFence("office", "公司", 31.2, 121.4, 500.0)
        )

        val result = LocationFenceStore.deleteFence(fences, "home")

        assertEquals(1, result.size)
        assertTrue(result.none { it.id == "home" })
    }
}
