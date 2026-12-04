package com.example.app.features.example.types

import kotlinx.serialization.Serializable

@Serializable
enum class ExampleFilter {
    ALL,
    ACTIVE,
    DONE,
}

@Serializable
data class ExampleItem(
    val id: Int,
    val title: String,
    val completed: Boolean = false,
)

@Serializable
data class ExampleState(
    val items: List<ExampleItem> = emptyList(),
    val filter: ExampleFilter = ExampleFilter.ALL,
    val errorMessage: String? = null,
)
