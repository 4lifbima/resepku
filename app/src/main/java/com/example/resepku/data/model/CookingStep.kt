package com.example.resepku.data.model

data class CookingStep(
    val stepNumber: Int,
    val description: String,
    val imageUrl: String? = null,
    val timerDuration: Int? = null // in seconds
)
