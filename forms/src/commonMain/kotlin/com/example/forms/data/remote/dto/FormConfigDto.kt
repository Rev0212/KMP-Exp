package com.example.forms.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FormConfigDto(
    @SerialName("formId") val formId: String,
    @SerialName("version") val version: Int = 1,
    @SerialName("title") val title: String,
    @SerialName("description") val description: String? = null,
    @SerialName("config") val config: FormBehaviorDto? = null,
    @SerialName("pages") val pages: List<FormPageDto> = emptyList()
)

@Serializable
data class FormBehaviorDto(
    @SerialName("allowBackNavigation") val allowBackNavigation: Boolean = true,
    @SerialName("showProgress") val showProgress: Boolean = true,
    @SerialName("labels") val labels: FormLabelsDto? = null
)

@Serializable
data class FormLabelsDto(
    @SerialName("next") val next: String = "Next",
    @SerialName("previous") val previous: String = "Back",
    @SerialName("submit") val submit: String = "Submit"
)
