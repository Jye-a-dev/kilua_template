package com.example.app

import com.example.app.pages.HomePage
import dev.kilua.Application
import dev.kilua.compose.root
import dev.kilua.startApplication

class App : Application() {
    override fun start() {
        root("root") {
            HomePage()
        }
    }
}

fun main() {
    startApplication(::App)
}
