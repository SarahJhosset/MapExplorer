package com.ucb.mapexplorer.social.domain.repository

import com.ucb.mapexplorer.social.domain.model.FriendActivityModel
import com.ucb.mapexplorer.social.domain.model.FriendModel
import com.ucb.mapexplorer.social.domain.model.RecommendationModel

interface SocialRepository {
    suspend fun getFriends(userId: String): List<FriendModel>
    suspend fun getFriendActivity(userId: String): List<FriendActivityModel>
    suspend fun getNearbyRecommendations(
        userId: String,
        latitude: Double,
        longitude: Double
    ): List<RecommendationModel>
}