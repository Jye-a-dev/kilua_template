package com.example.app.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.example.app.config.AppConfig
import com.example.app.features.example.components.ExamplePanel
import com.example.app.features.example.services.ExampleService
import dev.kilua.core.IComponent
import dev.kilua.html.div
import dev.kilua.html.h1
import dev.kilua.html.header
import dev.kilua.html.main
import dev.kilua.html.p
import dev.kilua.html.span

@Composable
fun IComponent.HomePage() {
    val exampleService = remember { ExampleService() }

    main(className = "mx-auto max-w-3xl px-4 py-12 sm:px-6") {
        header(className = "mb-8 space-y-2") {
            div(className = "inline-flex items-center gap-2 rounded-full border border-indigo-500/30 bg-indigo-500/10 px-3 py-1") {
                span(className = "text-xs font-semibold tracking-wide text-indigo-300") {
                    +"${AppConfig.APP_NAME} v${AppConfig.APP_VERSION}"
                }
            }
            h1(className = "text-3xl font-bold tracking-tight text-white sm:text-4xl") {
                +"Kilua + Compose Web Template"
            }
            p(className = "text-sm text-slate-400") {
                +"Kotlin/Wasm & Kotlin/JS composable web starter with Tailwind CSS v4 and strict TypeScript tooling."
            }
        }

        ExamplePanel(service = exampleService)
    }
}
