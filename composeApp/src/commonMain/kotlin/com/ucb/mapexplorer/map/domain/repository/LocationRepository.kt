package com.ucb.mapexplorer.map.domain.repository

import com.ucb.mapexplorer.map.domain.model.PlayerLocationModel
import kotlinx.coroutines.flow.Flow

interface LocationRepository {
    fun observeLocation(): Flow<PlayerLocationModel>
    suspend fun getCurrentLocation(): PlayerLocationModel?
}