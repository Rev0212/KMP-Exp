package com.example.forms.domain.model

class FormException(val error: FormError) : Exception(error.toString())
