package com.ucb.mapexplorer.quiz.domain.model

data class QuizResultModel(
    val isCorrect: Boolean,
    val pointsEarned: Int,
    val correctAnswer: String,
    val explanation: String = ""  // texto que aparece si falla
)