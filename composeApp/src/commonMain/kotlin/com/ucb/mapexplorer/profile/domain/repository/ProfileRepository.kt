package com.ucb.mapexplorer.profile.domain.repository

import com.ucb.mapexplorer.profile.domain.model.AvatarModel
import com.ucb.mapexplorer.profile.domain.model.ProfileModel

interface ProfileRepository {
    suspend fun getProfile(userId: String): ProfileModel?
    suspend fun updateProfile(profile: ProfileModel): Boolean
    suspend fun getAvailableAvatars(): List<AvatarModel>
    suspend fun selectAvatar(userId: String, avatarId: String): Boolean
}