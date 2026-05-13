package com.ucb.mapexplorer.social.domain.model

data class FriendActivityModel(
    val friendName: String,
    val action: String,       // "visitó", "recomendó", "descubrió"
    val placeName: String,
    val timestamp: Long
) {
    val displayText: String
        get() = "$friendName $action $placeName"
}