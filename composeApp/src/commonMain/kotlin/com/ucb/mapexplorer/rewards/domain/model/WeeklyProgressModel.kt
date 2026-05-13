package com.ucb.mapexplorer.reward.domain.model

data class WeeklyProgressModel(
    val placesVisited: Int = 0,
    val recommendationsMade: Int = 0,
    val kmWalked: Double = 0.0,
    val targetPlaces: Int = 3,
    val targetRecommendations: Int = 2,
    val targetKm: Double = 5.0
)