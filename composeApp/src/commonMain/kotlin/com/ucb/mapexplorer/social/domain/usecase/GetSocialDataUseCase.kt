package com.ucb.mapexplorer.social.domain.usecase

import com.ucb.mapexplorer.social.domain.model.FriendActivityModel
import com.ucb.mapexplorer.social.domain.model.FriendModel
import com.ucb.mapexplorer.social.domain.model.RecommendationModel
import com.ucb.mapexplorer.social.domain.repository.SocialRepository

class GetSocialDataUseCase(
    private val repository: SocialRepository
) {
    data class SocialData(
        val friends: List<FriendModel>,
        val activity: List<FriendActivityModel>,
        val recommendations: List<RecommendationModel>
    )

    suspend operator fun invoke(
        userId: String,
        latitude: Double,
        longitude: Double
    ): SocialData {
        return SocialData(
            friends         = repository.getFriends(userId),
            activity        = repository.getFriendActivity(userId),
            recommendations = repository.getNearbyRecommendations(userId, latitude, longitude)
        )
    }
}