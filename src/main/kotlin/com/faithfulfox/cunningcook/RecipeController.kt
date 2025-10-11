package com.faithfulfox.cunningcook

import com.faithfulfox.cunningcook.service.RecipeService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.net.URI
import kotlin.jvm.optionals.getOrNull

@RestController
@RequestMapping("/v1/recipes")
class RecipeController(
    private val recipeService: RecipeService
) {

    @GetMapping("")
    fun loadRecipes(): ResponseEntity<List<RecipeDto>> =
        ResponseEntity.ok(recipeService.getRecipes())

    @GetMapping("/{id}")
    fun getRecipe(@PathVariable id: String): ResponseEntity<RecipeDto> =
        recipeService.findRecipe(id)
            .getOrNull()
            .toResponseEntity()

    @PostMapping
    fun postRecipe(
        @Valid @RequestBody recipeDto: RecipeDto
    ): ResponseEntity<RecipeDto> {
        val addedRecipe = recipeService.addRecipe(recipeDto)

        return ResponseEntity.created(URI("/${addedRecipe.id}")).build()
    }

    @PutMapping
    fun putRecipe(
        @Valid @RequestBody recipeDto: RecipeDto
    ): ResponseEntity<RecipeDto> {
        return recipeService.updateRecipe(recipeDto).toResponseEntity()
    }

    @DeleteMapping("/{id}")
    fun deleteRecipe(
        @PathVariable("id") id: String
    ) {
        return recipeService.deleteRecipe(id)
    }

    private fun RecipeDto?.toResponseEntity(): ResponseEntity<RecipeDto> =
        this?.let { ResponseEntity.ok(it) } ?: ResponseEntity.notFound().build()

}

