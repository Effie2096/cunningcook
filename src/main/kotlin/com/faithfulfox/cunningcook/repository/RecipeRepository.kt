package com.faithfulfox.cunningcook.repository

import com.faithfulfox.cunningcook.RecipeDto
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface RecipeRepository : JpaRepository<RecipeDto, String>
