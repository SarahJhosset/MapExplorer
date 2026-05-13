package com.ucb.mapexplorer.social.domain.model

data class RecommendationModel(
    val id: String,
    val placeName: String,
    val description: String,
    val distanceKm: Double,
    val imageUrl: String = "",
    val zoneId: String = ""
)