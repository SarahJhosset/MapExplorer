package com.ucb.mapexplorer.profile.domain.model

data class AvatarModel(
    val id: String,
    val name: String,
    val isUnlocked: Boolean = false
)