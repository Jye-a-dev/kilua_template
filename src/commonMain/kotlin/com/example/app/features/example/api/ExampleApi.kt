package com.example.app.features.example.api

import com.example.app.features.example.types.ExampleItem
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object ExampleApi {
    private val json =
        Json {
            prettyPrint = true
            ignoreUnknownKeys = true
        }

    fun fetchInitialItems(): List<ExampleItem> =
        listOf(
            ExampleItem(id = 1, title = "Kotlin Multiplatform (Wasm + JS)", completed = true),
            ExampleItem(id = 2, title = "Compose Runtime + Kilua Root", completed = true),
            ExampleItem(id = 3, title = "Tailwind CSS v4 + TypeScript Tooling", completed = false),
        )

    fun serializeItems(items: List<ExampleItem>): String = json.encodeToString(items)
}
