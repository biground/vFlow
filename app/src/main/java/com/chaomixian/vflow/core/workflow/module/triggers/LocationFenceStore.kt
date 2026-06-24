package com.chaomixian.vflow.core.workflow.module.triggers

import android.content.Context
import androidx.core.content.edit
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class LocationFenceStore(context: Context) {
    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAll(): List<LocationFence> {
        val json = prefs.getString(KEY_FENCES, null) ?: return emptyList()
        val type = object : TypeToken<List<LocationFence>>() {}.type
        return runCatching {
            val fences: List<LocationFence?>? = gson.fromJson(json, type)
            fences.orEmpty()
                .mapNotNull { it }
                .map { normalizeFence(it) }
                .filter { it.isValid() }
                .sortedBy { it.name }
        }.getOrDefault(emptyList())
    }

    fun findById(id: String): LocationFence? {
        return getAll().firstOrNull { it.id == id }
    }

    fun save(fence: LocationFence): LocationFence {
        val current = getAll()
        val normalized = normalizeFence(
            fence.copy(
                createdAt = current.firstOrNull { it.id == fence.id }?.createdAt ?: fence.createdAt
            )
        )
        saveAll(current.filterNot { it.id == normalized.id } + normalized)
        return normalized
    }

    fun upsert(snapshot: ResolvedLocationFence): LocationFence {
        val result = upsertSnapshot(getAll(), snapshot)
        saveAll(result.fences)
        return result.fences.first { it.id == result.selectedFenceId }
    }

    fun delete(id: String) {
        saveAll(deleteFence(getAll(), id))
    }

    private fun saveAll(fences: List<LocationFence>) {
        val normalized = fences
            .map { normalizeFence(it) }
            .filter { it.isValid() }
            .distinctBy { it.id }
            .sortedBy { it.name }
        prefs.edit {
            putString(KEY_FENCES, gson.toJson(normalized))
        }
    }

    companion object {
        const val PREFS_NAME = "location_trigger_fences"
        private const val KEY_FENCES = "fences"
        const val DEFAULT_RADIUS_METERS = 500.0
        private val gson = Gson()

        data class UpsertResult(
            val fences: List<LocationFence>,
            val selectedFenceId: String
        )

        fun normalizeFence(
            fence: LocationFence,
            now: Long = System.currentTimeMillis()
        ): LocationFence {
            val normalizedName = fence.name.trim().ifBlank { "位置围栏" }
            val normalizedRadius = fence.radiusMeters.takeIf { it > 0.0 } ?: DEFAULT_RADIUS_METERS
            val normalizedId = fence.id.trim().ifBlank {
                LocationFenceIds.fromSnapshot(
                    name = normalizedName,
                    latitude = fence.latitude,
                    longitude = fence.longitude,
                    radiusMeters = normalizedRadius
                )
            }
            val createdAt = fence.createdAt.takeIf { it > 0L } ?: now
            return fence.copy(
                id = normalizedId,
                name = normalizedName,
                radiusMeters = normalizedRadius,
                createdAt = createdAt,
                updatedAt = now
            )
        }

        fun upsertSnapshot(
            fences: List<LocationFence>,
            snapshot: ResolvedLocationFence,
            now: Long = System.currentTimeMillis()
        ): UpsertResult {
            val targetId = snapshot.id?.takeIf { it.isNotBlank() }
                ?: LocationFenceIds.fromSnapshot(
                    name = snapshot.name,
                    latitude = snapshot.latitude,
                    longitude = snapshot.longitude,
                    radiusMeters = snapshot.radiusMeters
                )
            val existing = fences.firstOrNull { it.id == targetId }
            val updated = normalizeFence(
                LocationFence(
                    id = targetId,
                    name = snapshot.name,
                    latitude = snapshot.latitude,
                    longitude = snapshot.longitude,
                    radiusMeters = snapshot.radiusMeters,
                    createdAt = existing?.createdAt ?: now,
                    updatedAt = now
                ),
                now = now
            )
            val next = fences.filterNot { it.id == targetId } + updated
            return UpsertResult(
                fences = next.sortedBy { it.name },
                selectedFenceId = updated.id
            )
        }

        fun deleteFence(fences: List<LocationFence>, id: String): List<LocationFence> {
            return fences.filterNot { it.id == id }
        }
    }
}
