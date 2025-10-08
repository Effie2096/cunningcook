package com.faithfulfox.cunningcook

import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.MapKeyColumn
import jakarta.persistence.OrderColumn
import jakarta.persistence.Table
import org.hibernate.validator.constraints.UUID as UUIDConstraint

@Entity
@Table(name="recipes")
data class RecipeDto(
    @field:UUIDConstraint
    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    var id: String? = null,

    // Metadata Map
    @ElementCollection
    @CollectionTable(
        name = "recipe_metadata",
        joinColumns = [JoinColumn(name = "recipe_id")]
    )
    @MapKeyColumn(name = "meta_key")
    @Column(name = "metadata")
    var metadata: MutableMap<String, String>? = null,

    // Ingredients Map
    @ElementCollection
    @CollectionTable(
        name = "recipe_ingredient",
        joinColumns = [JoinColumn(name = "recipe_id")]
    )
    @MapKeyColumn(name = "ingredient_name")
    @Column(name = "quantity")
    var ingredients: MutableMap<String, String>? = null,

    // Method Steps (ordered list)
    @ElementCollection
    @CollectionTable(
        name = "recipe_step",
        joinColumns = [JoinColumn(name = "recipe_id")]
    )
    @OrderColumn(name = "step_number")
    @Column(name = "instruction")
    var method: MutableList<String>? = null
)