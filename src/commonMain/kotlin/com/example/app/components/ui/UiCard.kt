package com.example.app.components.ui

import androidx.compose.runtime.Composable
import dev.kilua.core.IComponent
import dev.kilua.html.div
import dev.kilua.html.h2
import dev.kilua.html.p

@Composable
fun IComponent.UiCard(
    title: String,
    subtitle: String? = null,
    extraClass: String = "",
    content: @Composable IComponent.() -> Unit,
) {
    val baseClasses = "rounded-2xl border border-slate-800 bg-slate-900/80 p-6 shadow-xl"
    val fullClass = if (extraClass.isNotBlank()) "$baseClasses $extraClass" else baseClasses

    div(className = fullClass) {
        div(className = "mb-4") {
            h2(className = "text-lg font-semibold text-slate-100") {
                +title
            }
            if (!subtitle.isNullOrBlank()) {
                p(className = "mt-1 text-sm text-slate-400") {
                    +subtitle
                }
            }
        }
        content()
    }
}
