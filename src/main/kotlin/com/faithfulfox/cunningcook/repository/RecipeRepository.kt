package com.faithfulfox.cunningcook.repository

import com.faithfulfox.cunningcook.RecipeEntity
import org.springframework.data.jpa.repository.JpaRepository

interface RecipeRepository : JpaRepository<RecipeEntity, String>
