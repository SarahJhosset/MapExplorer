package com.ucb.mapexplorer.social.domain.model

data class FriendModel(
    val userId: String,
    val username: String,
    val avatarId: String = "avatar_default",
    val lastActivity: String = ""
)