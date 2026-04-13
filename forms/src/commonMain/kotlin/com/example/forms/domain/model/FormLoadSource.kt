package com.example.forms.domain.model

sealed class FormLoadSource {
    data class Remote(val formId: String) : FormLoadSource()
    data class Local(val form: Form) : FormLoadSource()
}
