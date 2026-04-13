package com.example.forms.domain.model

enum class TextInputType {
    TEXT,
    EMAIL,
    PHONE,
    NUMBER,
    NUMERIC_DECIMAL;

    companion object {
        fun fromString(value: String): TextInputType =
            entries.firstOrNull { it.name == value.uppercase() } ?: TEXT
    }
}
