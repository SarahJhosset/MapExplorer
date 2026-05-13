package com.ucb.mapexplorer.map.domain.usecase

import com.ucb.mapexplorer.map.domain.repository.ZoneRepository

class UnlockZoneUseCase(
    private val repository: ZoneRepository
) {
    suspend operator fun invoke(userId: String, zoneId: String): Boolean {
        return repository.unlockZone(userId, zoneId)
    }
}