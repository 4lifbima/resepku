package com.example.resepku.data.repository

import com.example.resepku.data.local.RecipeDao
import com.example.resepku.data.local.RecipeEntity
import com.example.resepku.data.local.toEntity
import com.example.resepku.data.local.toRecipe
import com.example.resepku.data.model.Category
import com.example.resepku.data.model.CookingStep
import com.example.resepku.data.model.Ingredient
import com.example.resepku.data.model.Recipe
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RecipeRepository(
    private val recipeDao: RecipeDao,
    private val gson: Gson = Gson()
) {
    
    fun getAllRecipes(): Flow<List<Recipe>> {
        return recipeDao.getAllRecipes().map { entities ->
            entities.map { it.toRecipeWithParsing() }
        }
    }
    
    suspend fun getRecipeById(id: String): Recipe? {
        return recipeDao.getRecipeById(id)?.toRecipeWithParsing()
    }
    
    fun getRecipesByCategory(category: Category): Flow<List<Recipe>> {
        return recipeDao.getRecipesByCategory(category.name).map { entities ->
            entities.map { it.toRecipeWithParsing() }
        }
    }
    
    fun getFavoriteRecipes(): Flow<List<Recipe>> {
        return recipeDao.getFavoriteRecipes().map { entities ->
            entities.map { it.toRecipeWithParsing() }
        }
    }
    
    fun searchRecipes(query: String): Flow<List<Recipe>> {
        return recipeDao.searchRecipes(query).map { entities ->
            entities.map { it.toRecipeWithParsing() }
        }
    }
    
    fun getTrendingRecipes(limit: Int = 10): Flow<List<Recipe>> {
        return recipeDao.getTrendingRecipes(limit).map { entities ->
            entities.map { it.toRecipeWithParsing() }
        }
    }
    
    fun getRecentRecipes(limit: Int = 10): Flow<List<Recipe>> {
        return recipeDao.getRecentRecipes(limit).map { entities ->
            entities.map { it.toRecipeWithParsing() }
        }
    }
    
    suspend fun insertRecipe(recipe: Recipe) {
        val ingredientsJson = gson.toJson(recipe.ingredients)
        val stepsJson = gson.toJson(recipe.steps)
        recipeDao.insertRecipe(recipe.toEntity(ingredientsJson, stepsJson))
    }
    
    suspend fun insertRecipes(recipes: List<Recipe>) {
        val entities = recipes.map { recipe ->
            val ingredientsJson = gson.toJson(recipe.ingredients)
            val stepsJson = gson.toJson(recipe.steps)
            recipe.toEntity(ingredientsJson, stepsJson)
        }
        recipeDao.insertRecipes(entities)
    }
    
    suspend fun updateFavoriteStatus(id: String, isFavorite: Boolean) {
        recipeDao.updateFavoriteStatus(id, isFavorite)
    }
    
    suspend fun deleteRecipe(id: String) {
        recipeDao.deleteRecipeById(id)
    }
    
    private fun RecipeEntity.toRecipeWithParsing(): Recipe {
        val ingredientsList: List<Ingredient> = try {
            gson.fromJson(ingredients, object : TypeToken<List<Ingredient>>() {}.type)
        } catch (e: Exception) {
            emptyList()
        }
        
        val stepsList: List<CookingStep> = try {
            gson.fromJson(steps, object : TypeToken<List<CookingStep>>() {}.type)
        } catch (e: Exception) {
            emptyList()
        }
        
        return toRecipe(ingredientsList, stepsList)
    }
}
