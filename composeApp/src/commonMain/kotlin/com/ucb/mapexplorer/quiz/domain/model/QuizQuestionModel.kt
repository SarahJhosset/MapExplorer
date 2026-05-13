package com.ucb.mapexplorer.quiz.domain.model

data class QuizQuestionModel(
    val id: String,
    val zoneId: String,           // a qué zona pertenece
    val question: String,
    val options: List<String>,    // 3 opciones como en el diseño
    val correctIndex: Int,        // índice de la respuesta correcta
    val pointsReward: Int = 20
)