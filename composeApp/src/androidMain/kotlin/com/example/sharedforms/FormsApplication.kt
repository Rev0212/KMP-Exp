package com.example.sharedforms

import android.app.Application
import com.example.forms.presentation.di.formsModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class FormsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@FormsApplication)
            modules(
                formsModule(
                    baseUrl = "https://api.example.com", // TODO: replace with your API base URL
                    debug = true
                )
            )
        }
    }
}
