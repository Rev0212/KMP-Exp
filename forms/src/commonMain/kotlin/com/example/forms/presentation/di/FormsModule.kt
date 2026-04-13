package com.example.forms.presentation.di

import com.example.forms.data.di.formsDataModule
import com.example.forms.data.remote.FormsNetworkConfig
import org.koin.dsl.module

/**
 * Convenience function that wires all Forms DI modules together.
 *
 * Usage on Android (in Application.onCreate):
 *   startKoin {
 *       androidContext(this@App)
 *       modules(formsModule(baseUrl = "https://api.example.com"))
 *   }
 *
 * Usage on iOS (in MainViewController.kt):
 *   startKoin {
 *       modules(formsModule(baseUrl = "https://api.example.com"))
 *   }
 */
fun formsModule(baseUrl: String, debug: Boolean = false) = listOf(
    module { single { FormsNetworkConfig(baseUrl = baseUrl, debug = debug) } },
    formsDataModule,
    formsDomainModule,
    formsPresentationModule
)
