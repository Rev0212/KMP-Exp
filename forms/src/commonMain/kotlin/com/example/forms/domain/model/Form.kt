package com.example.forms.domain.model

data class Form(
    val id: String,
    val version: Int,
    val title: String,
    val description: String?,
    val pages: List<FormPage>,
    val behavior: FormBehavior
)
