package com.example.app.components.ui

import androidx.compose.runtime.Composable
import dev.kilua.core.IComponent
import dev.kilua.html.ButtonType
import dev.kilua.html.button

enum class ButtonVariant {
    PRIMARY,
    SECONDARY,
    DANGER,
}

@Composable
fun IComponent.UiButton(
    label: String,
    variant: ButtonVariant = ButtonVariant.PRIMARY,
    type: ButtonType = ButtonType.Button,
    extraClass: String = "",
    onClick: () -> Unit,
) {
    val variantClasses =
        when (variant) {
            ButtonVariant.PRIMARY ->
                "bg-indigo-600 text-white hover:bg-indigo-500 focus-visible:ring-indigo-400"
            ButtonVariant.SECONDARY ->
                "bg-slate-800 text-slate-200 border border-slate-700 hover:bg-slate-700 focus-visible:ring-slate-500"
            ButtonVariant.DANGER ->
                "bg-rose-600/90 text-white hover:bg-rose-500 focus-visible:ring-rose-400"
        }
    val baseClasses =
        "inline-flex items-center justify-center rounded-lg px-4 py-2 text-sm font-medium " +
            "transition-colors focus-visible:outline-none focus-visible:ring-2 cursor-pointer"
    val fullClass = if (extraClass.isNotBlank()) "$baseClasses $variantClasses $extraClass" else "$baseClasses $variantClasses"

    button(label = label, type = type, className = fullClass) {
        onClick { onClick() }
    }
}
