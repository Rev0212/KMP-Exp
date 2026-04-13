package com.example.forms.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ValidationRuleDto(
    @SerialName("rule") val rule: String,
    @SerialName("value") val value: Int? = null
)
