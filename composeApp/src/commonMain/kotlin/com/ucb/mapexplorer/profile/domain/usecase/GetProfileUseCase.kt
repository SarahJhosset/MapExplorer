package com.ucb.mapexplorer.profile.domain.usecase

import com.ucb.mapexplorer.profile.domain.model.ProfileModel
import com.ucb.mapexplorer.profile.domain.repository.ProfileRepository

class GetProfileUseCase(
    private val repository: ProfileRepository
) {
    suspend operator fun invoke(userId: String): ProfileModel? {
        return repository.getProfile(userId)
    }
}