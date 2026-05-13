package com.ucb.mapexplorer.reward.domain.model

data class BadgeModel(
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String = "",
    val isUnlocked: Boolean = false
)