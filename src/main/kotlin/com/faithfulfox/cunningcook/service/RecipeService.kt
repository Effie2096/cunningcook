package com.faithfulfox.cunningcook.service

import com.faithfulfox.cunningcook.RecipeDto
import com.faithfulfox.cunningcook.RecipeEntity
import com.faithfulfox.cunningcook.repository.RecipeRepository
import org.springframework.stereotype.Service
import java.util.*

@Service
class RecipeService(
    private val recipeRepository: RecipeRepository
) {

    fun getRecipes() =
        recipeRepository.findAll()
            .map(RecipeEntity::toDto)

    fun findRecipe(recipeId: String): Optional<RecipeDto> {
        return recipeRepository
            .findById(recipeId)
            .map(RecipeEntity::toDto)
    }

    fun addRecipe(recipe: RecipeDto): RecipeDto {
        return recipeRepository
            .save(
                recipe.toEntity().apply { this.id = null }
            )
            .toDto()
    }

    fun updateRecipe(recipe: RecipeDto): RecipeDto {
        return recipeRepository
            .save(recipe.toEntity())
            .toDto()
    }

    fun deleteRecipe(recipeId: String) {
        recipeRepository.deleteById(recipeId)
    }
}