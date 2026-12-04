package com.example.app.features.example.services

import com.example.app.features.example.api.ExampleApi
import com.example.app.features.example.schemas.CreateExampleInput
import com.example.app.features.example.schemas.ExampleSchema
import com.example.app.features.example.schemas.ValidationResult
import com.example.app.features.example.types.ExampleFilter
import com.example.app.features.example.types.ExampleItem
import com.example.app.features.example.types.ExampleState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ExampleService {
    private val _state =
        MutableStateFlow(
            ExampleState(items = ExampleApi.fetchInitialItems()),
        )
    val state: StateFlow<ExampleState> = _state.asStateFlow()

    private var nextId = 4

    fun addItem(rawTitle: String): Boolean =
        when (val result = ExampleSchema.validate(CreateExampleInput(rawTitle))) {
            is ValidationResult.Invalid -> {
                _state.update { it.copy(errorMessage = result.message) }
                false
            }
            is ValidationResult.Valid -> {
                val newItem = ExampleItem(id = nextId++, title = result.normalizedTitle)
                _state.update { current ->
                    current.copy(
                        items = current.items + newItem,
                        errorMessage = null,
                    )
                }
                true
            }
        }

    fun toggleItem(id: Int) {
        _state.update { current ->
            current.copy(
                items =
                    current.items.map { item ->
                        if (item.id == id) item.copy(completed = !item.completed) else item
                    },
            )
        }
    }

    fun deleteItem(id: Int) {
        _state.update { current ->
            current.copy(items = current.items.filterNot { it.id == id })
        }
    }

    fun setFilter(filter: ExampleFilter) {
        _state.update { it.copy(filter = filter) }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }

    fun exportJson(): String = ExampleApi.serializeItems(_state.value.items)
}
