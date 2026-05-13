package com.ucb.mapexplorer.quiz.domain.usecase

import com.ucb.mapexplorer.quiz.domain.model.QuizQuestionModel
import com.ucb.mapexplorer.quiz.domain.repository.QuizRepository

class GetQuizForZoneUseCase(
    private val repository: QuizRepository
) {
    suspend operator fun invoke(zoneId: String): QuizQuestionModel? {
        return repository.getQuestionForZone(zoneId)
    }
}