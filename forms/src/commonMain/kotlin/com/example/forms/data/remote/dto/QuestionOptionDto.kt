package com.example.forms.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuestionOptionDto(
    @SerialName("id") val id: String,
    @SerialName("label") val label: String,
    @SerialName("value") val value: String,
    @SerialName("isDefault") val isDefault: Boolean = false
)
