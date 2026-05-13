package com.ucb.mapexplorer.profile.domain.model

data class ProfileModel(
    val userId: String,
    val username: String,
    val description: String = "",
    val rank: String = "Aventurero",
    val avatarId: String = "avatar_default",  // ID del avatar elegido
    val badges: List<String> = emptyList()
)