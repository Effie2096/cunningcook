package com.faithfulfox.cunningcook.service

import com.faithfulfox.cunningcook.RecipeDto
import com.faithfulfox.cunningcook.repository.RecipeRepository
import org.springframework.stereotype.Service
import java.util.Optional

@Service
class RecipeService(
    private val recipeRepository: RecipeRepository
) {

    fun getRecipes() = recipeRepository.findAll()

    fun findRecipe(recipeId: String): Optional<RecipeDto> {
        return recipeRepository.findById(recipeId)
    }

    fun addRecipe(recipe: RecipeDto): RecipeDto {
        return recipeRepository.save(recipe)
    }

    fun updateRecipe(recipe: RecipeDto): RecipeDto {
        return recipeRepository.save(recipe)
    }

    fun deleteRecipe(recipeId: String) {
        recipeRepository.deleteById(recipeId)
    }

    fun idValid(recipeId: String): Boolean {
        return recipeRepository.findById(recipeId).isEmpty && recipeId.isNotBlank()
    }
}