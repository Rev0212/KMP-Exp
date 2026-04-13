package com.example.forms.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FormResponseDto(
    @SerialName("formId") val formId: String,
    @SerialName("formVersion") val formVersion: Int,
    @SerialName("submittedAt") val submittedAt: String,
    @SerialName("answers") val answers: List<AnswerDto>
)
