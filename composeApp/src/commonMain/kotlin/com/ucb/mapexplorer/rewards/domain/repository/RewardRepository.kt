package com.ucb.mapexplorer.reward.domain.repository

import com.ucb.mapexplorer.reward.domain.model.BadgeModel
import com.ucb.mapexplorer.reward.domain.model.PlayerRankModel
import com.ucb.mapexplorer.reward.domain.model.RecentActivityModel
import com.ucb.mapexplorer.reward.domain.model.WeeklyProgressModel

interface RewardRepository {
    suspend fun getPlayerRank(userId: String): PlayerRankModel
    suspend fun getBadges(userId: String): List<BadgeModel>
    suspend fun getWeeklyProgress(userId: String): WeeklyProgressModel
    suspend fun getRecentActivity(userId: String): List<RecentActivityModel>
    suspend fun addPoints(userId: String, points: Int)
}