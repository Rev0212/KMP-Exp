package com.example.forms.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AnswerDto(
    @SerialName("questionId") val questionId: String,
    @SerialName("type") val type: String,
    @SerialName("value") val value: String? = null,
    @SerialName("selectedOptionId") val selectedOptionId: String? = null,
    @SerialName("selectedOptionIds") val selectedOptionIds: List<String>? = null
)
