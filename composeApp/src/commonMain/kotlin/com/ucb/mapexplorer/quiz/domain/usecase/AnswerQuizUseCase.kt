package com.ucb.mapexplorer.quiz.domain.usecase

import com.ucb.mapexplorer.quiz.domain.model.QuizQuestionModel
import com.ucb.mapexplorer.quiz.domain.model.QuizResultModel

class AnswerQuizUseCase {
    operator fun invoke(
        question: QuizQuestionModel,
        selectedIndex: Int
    ): QuizResultModel {
        val isCorrect = selectedIndex == question.correctIndex
        return QuizResultModel(
            isCorrect = isCorrect,
            pointsEarned = if (isCorrect) question.pointsReward else 0,
            correctAnswer = question.options[question.correctIndex]
        )
    }
}