package com.ucb.mapexplorer.quiz.domain.repository

import com.ucb.mapexplorer.quiz.domain.model.QuizQuestionModel

interface QuizRepository {
    suspend fun getQuestionForZone(zoneId: String): QuizQuestionModel?
    suspend fun getAllQuestions(): List<QuizQuestionModel>
}