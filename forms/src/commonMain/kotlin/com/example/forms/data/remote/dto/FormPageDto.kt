package com.example.forms.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FormPageDto(
    @SerialName("id") val id: String,
    @SerialName("title") val title: String? = null,
    @SerialName("questions") val questions: List<QuestionDto> = emptyList()
)
