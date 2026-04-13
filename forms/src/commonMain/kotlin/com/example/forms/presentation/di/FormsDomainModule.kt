package com.example.forms.presentation.di

import com.example.forms.domain.usecase.GetFormUseCase
import com.example.forms.domain.usecase.SubmitFormUseCase
import com.example.forms.domain.usecase.ValidatePageUseCase
import org.koin.dsl.module

val formsDomainModule = module {
    factory { GetFormUseCase(get()) }
    factory { SubmitFormUseCase(get()) }
    factory { ValidatePageUseCase() }
}
