package com.example.forms.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FormSubmissionReceiptDto(
    @SerialName("receiptId") val receiptId: String,
    @SerialName("formId") val formId: String,
    @SerialName("submittedAt") val submittedAt: String
)
