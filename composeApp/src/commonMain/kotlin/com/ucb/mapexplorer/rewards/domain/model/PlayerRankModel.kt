package com.ucb.mapexplorer.reward.domain.model

enum class PlayerRank(val label: String, val minZones: Int) {
    EXPLORER("Explorador",         0),
    ADVENTURER("Aventurero",       5),
    CULTURAL("Explorador Cultural", 10),
    LEGEND("Leyenda",              20)
}

data class PlayerRankModel(
    val rank: PlayerRank,
    val totalPoints: Int,
    val zonesUnlocked: Int
)