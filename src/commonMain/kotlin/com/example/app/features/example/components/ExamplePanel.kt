package com.example.app.features.example.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.app.components.ui.ButtonVariant
import com.example.app.components.ui.UiButton
import com.example.app.components.ui.UiCard
import com.example.app.features.example.services.ExampleService
import com.example.app.features.example.types.ExampleFilter
import dev.kilua.core.IComponent
import dev.kilua.form.check.checkBox
import dev.kilua.form.text.text
import dev.kilua.html.div
import dev.kilua.html.li
import dev.kilua.html.p
import dev.kilua.html.pre
import dev.kilua.html.span
import dev.kilua.html.ul

@Composable
fun IComponent.ExamplePanel(service: ExampleService) {
    val state by service.state.collectAsState()
    var draftTitle by remember { mutableStateOf("") }
    var showJson by remember { mutableStateOf(false) }

    val filteredItems =
        when (state.filter) {
            ExampleFilter.ALL -> state.items
            ExampleFilter.ACTIVE -> state.items.filter { !it.completed }
            ExampleFilter.DONE -> state.items.filter { it.completed }
        }

    UiCard(
        title = "Interactive Feature Module",
        subtitle = "StateFlow + Compose Runtime + kotlinx.serialization",
    ) {
        div(className = "flex flex-col gap-3 sm:flex-row") {
            text(
                value = draftTitle,
                placeholder = "Add a new task (min 2 chars)...",
                className =
                    "flex-1 rounded-lg border border-slate-700 bg-slate-950 px-3.5 py-2 text-sm " +
                        "text-slate-100 placeholder-slate-500 focus:border-indigo-500 focus:outline-none",
            ) {
                onInput {
                    draftTitle = this.value ?: ""
                    if (state.errorMessage != null) {
                        service.clearError()
                    }
                }
            }
            UiButton(
                label = "Add Item",
                variant = ButtonVariant.PRIMARY,
            ) {
                if (service.addItem(draftTitle)) {
                    draftTitle = ""
                }
            }
        }

        state.errorMessage?.let { error ->
            p(className = "mt-2 text-xs font-medium text-rose-400") {
                +error
            }
        }

        div(className = "mt-5 flex flex-wrap items-center justify-between gap-2 border-b border-slate-800 pb-3") {
            div(className = "flex gap-2") {
                ExampleFilter.entries.forEach { filter ->
                    val variant = if (state.filter == filter) ButtonVariant.PRIMARY else ButtonVariant.SECONDARY
                    UiButton(
                        label = filter.name.lowercase().replaceFirstChar { it.uppercase() },
                        variant = variant,
                        extraClass = "px-3 py-1 text-xs",
                    ) {
                        service.setFilter(filter)
                    }
                }
            }
            UiButton(
                label = if (showJson) "Hide JSON" else "Inspect JSON",
                variant = ButtonVariant.SECONDARY,
                extraClass = "px-3 py-1 text-xs",
            ) {
                showJson = !showJson
            }
        }

        ul(className = "mt-4 space-y-2") {
            filteredItems.forEach { item ->
                li(
                    className =
                        "flex items-center justify-between rounded-xl border border-slate-800 " +
                            "bg-slate-950/60 px-4 py-3",
                ) {
                    div(className = "flex items-center gap-3") {
                        checkBox(
                            value = item.completed,
                            className = "h-4 w-4 accent-indigo-500 cursor-pointer",
                        ) {
                            onClick { service.toggleItem(item.id) }
                        }
                        span(
                            className =
                                if (item.completed) {
                                    "text-sm text-slate-500 line-through"
                                } else {
                                    "text-sm text-slate-200"
                                },
                        ) {
                            +item.title
                        }
                    }
                    UiButton(
                        label = "Delete",
                        variant = ButtonVariant.DANGER,
                        extraClass = "px-2.5 py-1 text-xs",
                    ) {
                        service.deleteItem(item.id)
                    }
                }
            }
        }

        if (showJson) {
            pre(
                className =
                    "mt-4 overflow-x-auto rounded-xl border border-slate-800 bg-slate-950 p-4 " +
                        "text-xs text-emerald-400",
            ) {
                +service.exportJson()
            }
        }
    }
}
