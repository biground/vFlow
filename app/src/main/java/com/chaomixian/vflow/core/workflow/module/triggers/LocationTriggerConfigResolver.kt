package com.chaomixian.vflow.core.workflow.module.triggers

sealed class LocationTriggerFenceResolution {
    data class Valid(
        val fence: ResolvedLocationFence,
        val source: Source,
        val missingFenceId: String? = null
    ) : LocationTriggerFenceResolution()

    data class Invalid(
        val reason: Reason,
        val detail: String
    ) : LocationTriggerFenceResolution()

    enum class Source {
        FENCE_STORE,
        SNAPSHOT,
        SNAPSHOT_FALLBACK
    }

    enum class Reason {
        MISSING_FENCE,
        INVALID_LATITUDE,
        INVALID_LONGITUDE,
        INVALID_RADIUS
    }
}

object LocationTriggerConfigResolver {
    const val KEY_FENCE_ID = "fence_id"
    const val KEY_LATITUDE = "latitude"
    const val KEY_LONGITUDE = "longitude"
    const val KEY_RADIUS = "radius"
    const val KEY_LOCATION_NAME = "location_name"

    fun resolve(
        parameters: Map<String, Any?>,
        fenceLookup: (String) -> LocationFence?
    ): LocationTriggerFenceResolution {
        val fenceId = parameters[KEY_FENCE_ID]?.toString()?.trim().orEmpty()
        if (fenceId.isNotBlank()) {
            val storedFence = fenceLookup(fenceId)
            if (storedFence != null && storedFence.isValid()) {
                return LocationTriggerFenceResolution.Valid(
                    fence = ResolvedLocationFence(
                        id = storedFence.id,
                        name = storedFence.name,
                        latitude = storedFence.latitude,
                        longitude = storedFence.longitude,
                        radiusMeters = storedFence.radiusMeters
                    ),
                    source = LocationTriggerFenceResolution.Source.FENCE_STORE
                )
            }
        }

        return resolveSnapshot(parameters, fenceId.takeIf { it.isNotBlank() })
    }

    private fun resolveSnapshot(
        parameters: Map<String, Any?>,
        missingFenceId: String?
    ): LocationTriggerFenceResolution {
        val latitude = numberParameter(parameters, KEY_LATITUDE)
            ?: return LocationTriggerFenceResolution.Invalid(
                LocationTriggerFenceResolution.Reason.INVALID_LATITUDE,
                "纬度缺失或不是有效数字"
            )
        val longitude = numberParameter(parameters, KEY_LONGITUDE)
            ?: return LocationTriggerFenceResolution.Invalid(
                LocationTriggerFenceResolution.Reason.INVALID_LONGITUDE,
                "经度缺失或不是有效数字"
            )
        val radius = numberParameter(parameters, KEY_RADIUS)
            ?: return LocationTriggerFenceResolution.Invalid(
                LocationTriggerFenceResolution.Reason.INVALID_RADIUS,
                "半径缺失或不是有效数字"
            )

        if (latitude !in -90.0..90.0) {
            return LocationTriggerFenceResolution.Invalid(
                LocationTriggerFenceResolution.Reason.INVALID_LATITUDE,
                "纬度必须在 -90 到 90 之间"
            )
        }
        if (longitude !in -180.0..180.0) {
            return LocationTriggerFenceResolution.Invalid(
                LocationTriggerFenceResolution.Reason.INVALID_LONGITUDE,
                "经度必须在 -180 到 180 之间"
            )
        }
        if (radius <= 0.0) {
            return LocationTriggerFenceResolution.Invalid(
                LocationTriggerFenceResolution.Reason.INVALID_RADIUS,
                "半径必须大于 0"
            )
        }

        val locationName = parameters[KEY_LOCATION_NAME]?.toString()?.trim().orEmpty()
        return LocationTriggerFenceResolution.Valid(
            fence = ResolvedLocationFence(
                id = missingFenceId,
                name = locationName.ifBlank { "位置围栏" },
                latitude = latitude,
                longitude = longitude,
                radiusMeters = radius
            ),
            source = if (missingFenceId == null) {
                LocationTriggerFenceResolution.Source.SNAPSHOT
            } else {
                LocationTriggerFenceResolution.Source.SNAPSHOT_FALLBACK
            },
            missingFenceId = missingFenceId
        )
    }

    fun numberParameter(parameters: Map<String, Any?>, key: String): Double? {
        return when (val value = parameters[key]) {
            is Number -> value.toDouble()
            is String -> value.trim().toDoubleOrNull()
            else -> null
        }
    }
}
