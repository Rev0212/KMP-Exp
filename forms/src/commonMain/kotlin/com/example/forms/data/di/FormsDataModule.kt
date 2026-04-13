package com.example.forms.data.di

import com.example.forms.data.remote.FormsApiService
import com.example.forms.data.remote.KtorHttpClientFactory
import com.example.forms.data.repository.FormRepositoryImpl
import com.example.forms.domain.repository.FormRepository
import org.koin.dsl.module

val formsDataModule = module {
    single { KtorHttpClientFactory.create(get()) }
    single { FormsApiService(get(), get()) }
    single<FormRepository> { FormRepositoryImpl(get()) }
}
