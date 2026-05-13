package com.ucb.mapexplorer.map.domain.repository

import com.ucb.mapexplorer.map.domain.model.ZoneModel

interface ZoneRepository {
    suspend fun getAllZones(): List<ZoneModel>
    suspend fun getUnlockedZones(userId: String): List<ZoneModel>
    suspend fun unlockZone(userId: String, zoneId: String): Boolean
    suspend fun isZoneUnlocked(userId: String, zoneId: String): Boolean
}