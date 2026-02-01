package com.example.resepku.data.model

import java.util.Date

data class Recipe(
    val id: String,
    val title: String,
    val description: String,
    val prepTime: Int, // in minutes
    val cookTime: Int, // in minutes
    val servings: Int,
    val difficulty: Difficulty,
    val category: Category,
    val ingredients: List<Ingredient>,
    val steps: List<CookingStep>,
    val imageUrl: String,
    val videoUrl: String? = null,
    val authorName: String,
    val rating: Float,
    val isFavorite: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    val totalTime: Int get() = prepTime + cookTime
}
