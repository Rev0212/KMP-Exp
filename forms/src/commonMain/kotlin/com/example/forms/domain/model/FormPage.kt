package com.example.forms.domain.model

data class FormPage(
    val id: String,
    val pageIndex: Int,
    val title: String?,
    val questions: List<Question>
)
