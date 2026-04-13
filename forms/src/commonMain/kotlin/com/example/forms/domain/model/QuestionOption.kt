package com.example.forms.domain.model

data class QuestionOption(
    val id: String,
    val label: String,
    val value: String,
    val isDefault: Boolean = false
)
