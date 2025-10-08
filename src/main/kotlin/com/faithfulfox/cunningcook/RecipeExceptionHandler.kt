package com.faithfulfox.cunningcook

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class RecipeExceptionHandler {

    @ExceptionHandler(RecipeNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun onRecipeNotFound(error: RecipeNotFoundException) = mapOf(
        "errorCode" to "RECIPE_NOT_FOUND",
        "message" to error.message
    )

    @ExceptionHandler(MethodArgumentNotValidException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun onValidationFailed(error: MethodArgumentNotValidException): ResponseEntity<Map<String, Any>> {
        val map = mutableMapOf<String, Any>()
        error.bindingResult.fieldErrors.forEach { e ->
            map[e.field] = e.defaultMessage ?: "Validation failed"
        }

        return ResponseEntity
            .badRequest()
            .body(map)
    }
}