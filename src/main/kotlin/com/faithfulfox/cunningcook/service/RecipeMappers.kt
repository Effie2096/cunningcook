package com.faithfulfox.cunningcook.service

import com.faithfulfox.cunningcook.RecipeDto
import com.faithfulfox.cunningcook.RecipeEntity

fun RecipeEntity.toDto(): RecipeDto {
    return RecipeDto(
        id = this.id,
        metadata = this.metadata,
        ingredients = this.ingredients,
        method = this.method
    )
}

fun RecipeDto.toEntity(): RecipeEntity {
    return RecipeEntity(
        id = this.id,
        metadata = this.metadata,
        ingredients = this.ingredients,
        method = this.method
    )
}
