package com.example.forms.domain.model

sealed class ValidationRule {
    object Required : ValidationRule()
    data class MinLength(val min: Int) : ValidationRule()
    data class MaxLength(val max: Int) : ValidationRule()
    object EmailFormat : ValidationRule()
    object PhoneFormat : ValidationRule()
    data class MinSelections(val min: Int) : ValidationRule()
    data class MaxSelections(val max: Int) : ValidationRule()
}
