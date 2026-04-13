package com.example.forms.domain.model

sealed class Question(
    open val id: String,
    open val label: String,
    open val isRequired: Boolean,
    open val validationRules: List<ValidationRule>
) {
    data class SingleSelect(
        override val id: String,
        override val label: String,
        override val isRequired: Boolean,
        override val validationRules: List<ValidationRule>,
        val options: List<QuestionOption>,
        val allowDeselect: Boolean = false
    ) : Question(id, label, isRequired, validationRules)

    data class MultiSelect(
        override val id: String,
        override val label: String,
        override val isRequired: Boolean,
        override val validationRules: List<ValidationRule>,
        val options: List<QuestionOption>,
        val minSelections: Int = 0,
        val maxSelections: Int = Int.MAX_VALUE
    ) : Question(id, label, isRequired, validationRules)

    data class TextField(
        override val id: String,
        override val label: String,
        override val isRequired: Boolean,
        override val validationRules: List<ValidationRule>,
        val inputType: TextInputType = TextInputType.TEXT,
        val placeholder: String? = null,
        val maxLength: Int? = null,
        val minLength: Int? = null
    ) : Question(id, label, isRequired, validationRules)

    data class ButtonGroup(
        override val id: String,
        override val label: String,
        override val isRequired: Boolean,
        override val validationRules: List<ValidationRule>,
        val options: List<QuestionOption>,
        val allowMultiple: Boolean = false
    ) : Question(id, label, isRequired, validationRules)
}
