package com.example.forms.data.mapper

import com.example.forms.data.remote.dto.FormBehaviorDto
import com.example.forms.data.remote.dto.FormConfigDto
import com.example.forms.data.remote.dto.FormPageDto
import com.example.forms.data.remote.dto.QuestionDto
import com.example.forms.data.remote.dto.QuestionOptionDto
import com.example.forms.data.remote.dto.ValidationRuleDto
import com.example.forms.data.remote.dto.FormSubmissionReceiptDto
import com.example.forms.domain.model.Form
import com.example.forms.domain.model.FormBehavior
import com.example.forms.domain.model.FormPage
import com.example.forms.domain.model.FormSubmissionReceipt
import com.example.forms.domain.model.Question
import com.example.forms.domain.model.QuestionOption
import com.example.forms.domain.model.TextInputType
import com.example.forms.domain.model.ValidationRule

object FormMapper {

    fun FormConfigDto.toDomain(): Form = Form(
        id = formId,
        version = version,
        title = title,
        description = description,
        pages = pages.mapIndexed { index, page -> page.toDomain(index) },
        behavior = config?.toDomain() ?: FormBehavior()
    )

    private fun FormPageDto.toDomain(index: Int): FormPage = FormPage(
        id = id,
        pageIndex = index,
        title = title,
        questions = questions.mapNotNull { it.toDomain() }
    )

    private fun QuestionDto.toDomain(): Question? = when (type.uppercase()) {
        "SINGLE_SELECT" -> Question.SingleSelect(
            id = id,
            label = label,
            isRequired = required,
            validationRules = validationRules?.map { it.toDomain() } ?: emptyList(),
            options = options?.map { it.toDomain() } ?: emptyList(),
            allowDeselect = allowDeselect ?: false
        )
        "MULTI_SELECT" -> Question.MultiSelect(
            id = id,
            label = label,
            isRequired = required,
            validationRules = validationRules?.map { it.toDomain() } ?: emptyList(),
            options = options?.map { it.toDomain() } ?: emptyList(),
            minSelections = minSelections ?: 0,
            maxSelections = maxSelections ?: Int.MAX_VALUE
        )
        "TEXT_FIELD" -> Question.TextField(
            id = id,
            label = label,
            isRequired = required,
            validationRules = validationRules?.map { it.toDomain() } ?: emptyList(),
            inputType = TextInputType.fromString(inputType ?: "TEXT"),
            placeholder = placeholder,
            maxLength = maxLength,
            minLength = minLength
        )
        "BUTTON_GROUP" -> Question.ButtonGroup(
            id = id,
            label = label,
            isRequired = required,
            validationRules = validationRules?.map { it.toDomain() } ?: emptyList(),
            options = options?.map { it.toDomain() } ?: emptyList(),
            allowMultiple = allowMultiple ?: false
        )
        else -> null
    }

    private fun QuestionOptionDto.toDomain(): QuestionOption = QuestionOption(
        id = id,
        label = label,
        value = value,
        isDefault = isDefault
    )

    private fun ValidationRuleDto.toDomain(): ValidationRule = when (rule.uppercase()) {
        "REQUIRED" -> ValidationRule.Required
        "MIN_LENGTH" -> ValidationRule.MinLength(value ?: 1)
        "MAX_LENGTH" -> ValidationRule.MaxLength(value ?: Int.MAX_VALUE)
        "EMAIL_FORMAT" -> ValidationRule.EmailFormat
        "PHONE_FORMAT" -> ValidationRule.PhoneFormat
        "MIN_SELECTIONS" -> ValidationRule.MinSelections(value ?: 1)
        "MAX_SELECTIONS" -> ValidationRule.MaxSelections(value ?: Int.MAX_VALUE)
        else -> ValidationRule.Required
    }

    private fun FormBehaviorDto.toDomain(): FormBehavior = FormBehavior(
        allowBackNavigation = allowBackNavigation,
        showProgress = showProgress,
        nextButtonLabel = labels?.next ?: "Next",
        previousButtonLabel = labels?.previous ?: "Back",
        submitButtonLabel = labels?.submit ?: "Submit"
    )

    fun FormSubmissionReceiptDto.toDomain(): FormSubmissionReceipt = FormSubmissionReceipt(
        receiptId = receiptId,
        formId = formId,
        submittedAt = submittedAt
    )
}
