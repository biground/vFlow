package com.chaomixian.vflow.core.workflow.module.triggers

data class LocationFence(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val radiusMeters: Double,
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L
) {
    fun isValid(): Boolean {
        return id.isNotBlank() &&
                latitude in -90.0..90.0 &&
                longitude in -180.0..180.0 &&
                radiusMeters > 0.0
    }
}

data class ResolvedLocationFence(
    val id: String?,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val radiusMeters: Double
) {
    fun toLocationFence(now: Long = System.currentTimeMillis()): LocationFence {
        val fenceId = id?.takeIf { it.isNotBlank() } ?: LocationFenceIds.fromSnapshot(
            name = name,
            latitude = latitude,
            longitude = longitude,
            radiusMeters = radiusMeters
        )
        return LocationFence(
            id = fenceId,
            name = name,
            latitude = latitude,
            longitude = longitude,
            radiusMeters = radiusMeters,
            createdAt = now,
            updatedAt = now
        )
    }
}

object LocationFenceIds {
    fun fromSnapshot(
        name: String,
        latitude: Double,
        longitude: Double,
        radiusMeters: Double
    ): String {
        val normalizedName = name.trim().lowercase()
            .replace(Regex("[^a-z0-9\\u4e00-\\u9fa5]+"), "_")
            .trim('_')
            .ifBlank { "fence" }
        return listOf(
            normalizedName,
            (latitude * 1_000_000).toLong(),
            (longitude * 1_000_000).toLong(),
            radiusMeters.toInt()
        ).joinToString("_")
    }
}
