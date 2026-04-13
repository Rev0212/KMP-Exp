package com.example.sharedforms

import androidx.compose.ui.window.ComposeUIViewController
import com.example.forms.presentation.di.formsModule
import org.koin.compose.KoinApplication

fun MainViewController() = ComposeUIViewController {
    KoinApplication(application = {
        modules(
            formsModule(
                baseUrl = "https://api.example.com", // TODO: replace with your API base URL
                debug = true
            )
        )
    }) {
        App()
    }
}
