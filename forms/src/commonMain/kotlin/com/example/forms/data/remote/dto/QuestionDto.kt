package com.example.forms.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuestionDto(
    @SerialName("id") val id: String,
    @SerialName("type") val type: String,
    @SerialName("label") val label: String,
    @SerialName("required") val required: Boolean = false,
    @SerialName("options") val options: List<QuestionOptionDto>? = null,
    @SerialName("allowDeselect") val allowDeselect: Boolean? = null,
    @SerialName("minSelections") val minSelections: Int? = null,
    @SerialName("maxSelections") val maxSelections: Int? = null,
    @SerialName("inputType") val inputType: String? = null,
    @SerialName("placeholder") val placeholder: String? = null,
    @SerialName("maxLength") val maxLength: Int? = null,
    @SerialName("minLength") val minLength: Int? = null,
    @SerialName("allowMultiple") val allowMultiple: Boolean? = null,
    @SerialName("validationRules") val validationRules: List<ValidationRuleDto>? = null
)
