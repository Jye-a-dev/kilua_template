package com.example.app.features.example.schemas

import kotlinx.serialization.Serializable

@Serializable
data class CreateExampleInput(
    val title: String,
)

sealed class ValidationResult {
    data class Valid(
        val normalizedTitle: String,
    ) : ValidationResult()

    data class Invalid(
        val message: String,
    ) : ValidationResult()
}

object ExampleSchema {
    private const val MIN_TITLE_LENGTH = 2
    private const val MAX_TITLE_LENGTH = 80

    fun validate(input: CreateExampleInput): ValidationResult {
        val trimmed = input.title.trim()
        return when {
            trimmed.length < MIN_TITLE_LENGTH ->
                ValidationResult.Invalid("Title must be at least $MIN_TITLE_LENGTH characters.")
            trimmed.length > MAX_TITLE_LENGTH ->
                ValidationResult.Invalid("Title must be at most $MAX_TITLE_LENGTH characters.")
            else -> ValidationResult.Valid(trimmed)
        }
    }
}
