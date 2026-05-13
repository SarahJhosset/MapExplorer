package com.ucb.mapexplorer.map.domain.model

data class ZoneModel(
    val id: String,
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val radiusMeters: Double = 100.0,     // radio para desbloquear
    val isUnlocked: Boolean = false,
    val category: ZoneCategory = ZoneCategory.HISTORIC,
    val pointsValue: Int = 10,
    val imageUrl: String = ""
)