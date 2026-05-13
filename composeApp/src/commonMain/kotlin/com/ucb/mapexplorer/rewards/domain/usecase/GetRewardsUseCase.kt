package com.ucb.mapexplorer.reward.domain.usecase

import com.ucb.mapexplorer.reward.domain.model.BadgeModel
import com.ucb.mapexplorer.reward.domain.model.PlayerRankModel
import com.ucb.mapexplorer.reward.domain.model.RecentActivityModel
import com.ucb.mapexplorer.reward.domain.model.WeeklyProgressModel
import com.ucb.mapexplorer.reward.domain.repository.RewardRepository

class GetRewardsUseCase(
    private val repository: RewardRepository
) {
    data class RewardsData(
        val rank: PlayerRankModel,
        val badges: List<BadgeModel>,
        val weeklyProgress: WeeklyProgressModel,
        val recentActivity: List<RecentActivityModel>
    )

    suspend operator fun invoke(userId: String): RewardsData {
        return RewardsData(
            rank           = repository.getPlayerRank(userId),
            badges         = repository.getBadges(userId),
            weeklyProgress = repository.getWeeklyProgress(userId),
            recentActivity = repository.getRecentActivity(userId)
        )
    }
}