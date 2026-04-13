package com.example.forms.domain.model

sealed class FormError {
    data class NetworkError(val message: String) : FormError()
    data class NotFound(val formId: String) : FormError()
    data class ServerError(val code: Int) : FormError()
    data class ValidationError(val fieldErrors: Map<String, List<String>>) : FormError()
    data class Unknown(val message: String) : FormError()
}
