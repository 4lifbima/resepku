package com.example.resepku.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.resepku.data.model.Category
import com.example.resepku.data.model.CookingStep
import com.example.resepku.data.model.Difficulty
import com.example.resepku.data.model.Ingredient
import com.example.resepku.data.model.Recipe

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val prepTime: Int,
    val cookTime: Int,
    val servings: Int,
    val difficulty: String,
    val category: String,
    val ingredients: String, // JSON string
    val steps: String, // JSON string
    val imageUrl: String,
    val videoUrl: String?,
    val authorName: String,
    val rating: Float,
    val isFavorite: Boolean,
    val createdAt: Long
)

fun RecipeEntity.toRecipe(
    ingredientsList: List<Ingredient>,
    stepsList: List<CookingStep>
): Recipe {
    return Recipe(
        id = id,
        title = title,
        description = description,
        prepTime = prepTime,
        cookTime = cookTime,
        servings = servings,
        difficulty = Difficulty.valueOf(difficulty),
        category = Category.valueOf(category),
        ingredients = ingredientsList,
        steps = stepsList,
        imageUrl = imageUrl,
        videoUrl = videoUrl,
        authorName = authorName,
        rating = rating,
        isFavorite = isFavorite,
        createdAt = createdAt
    )
}

fun Recipe.toEntity(
    ingredientsJson: String,
    stepsJson: String
): RecipeEntity {
    return RecipeEntity(
        id = id,
        title = title,
        description = description,
        prepTime = prepTime,
        cookTime = cookTime,
        servings = servings,
        difficulty = difficulty.name,
        category = category.name,
        ingredients = ingredientsJson,
        steps = stepsJson,
        imageUrl = imageUrl,
        videoUrl = videoUrl,
        authorName = authorName,
        rating = rating,
        isFavorite = isFavorite,
        createdAt = createdAt
    )
}
