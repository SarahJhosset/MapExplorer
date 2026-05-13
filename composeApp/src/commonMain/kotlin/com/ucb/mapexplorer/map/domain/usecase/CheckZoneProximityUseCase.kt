package com.ucb.mapexplorer.map.domain.usecase

import com.ucb.mapexplorer.map.domain.model.PlayerLocationModel
import com.ucb.mapexplorer.map.domain.model.ZoneModel
import kotlin.math.*

class CheckZoneProximityUseCase {

    // Devuelve la zona más cercana si el jugador está dentro del radio
    operator fun invoke(
        playerLocation: PlayerLocationModel,
        zones: List<ZoneModel>
    ): ZoneModel? {
        return zones
            .filter { !it.isUnlocked }
            .firstOrNull { zone ->
                val distance = calculateDistance(
                    playerLocation.latitude, playerLocation.longitude,
                    zone.latitude, zone.longitude
                )
                distance <= zone.radiusMeters
            }
    }

    // Fórmula Haversine — distancia en metros entre dos coordenadas
    private fun calculateDistance(
        lat1: Double, lon1: Double,
        lat2: Double, lon2: Double
    ): Double {
        val earthRadius = 6371000.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2).pow(2) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLon / 2).pow(2)
        return earthRadius * 2 * atan2(sqrt(a), sqrt(1 - a))
    }
}