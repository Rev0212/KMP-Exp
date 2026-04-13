package com.example.forms.domain.model

data class FormBehavior(
    val allowBackNavigation: Boolean = true,
    val showProgress: Boolean = true,
    val nextButtonLabel: String = "Next",
    val previousButtonLabel: String = "Back",
    val submitButtonLabel: String = "Submit"
)
