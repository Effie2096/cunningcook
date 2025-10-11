package com.faithfulfox.cunningcook

import org.hibernate.validator.constraints.UUID as UUIDConstraint

data class RecipeDto(
    @field:UUIDConstraint
    val id: String?,
    val metadata: MutableMap<String, String>,
    val ingredients: MutableMap<String, String>,
    val method: MutableList<String>
)