package com.example.forms.presentation.di

import com.example.forms.presentation.FormViewModel
import org.koin.dsl.module

val formsPresentationModule = module {
    factory {
        FormViewModel(
            getFormUseCase = get(),
            submitFormUseCase = get(),
            validatePageUseCase = get()
        )
    }
}
