package com.example.forms.domain.usecase

import com.example.forms.domain.model.Form
import com.example.forms.domain.model.FormLoadSource
import com.example.forms.domain.repository.FormRepository

class GetFormUseCase(private val repository: FormRepository) {
    suspend operator fun invoke(source: FormLoadSource): Result<Form> {
        return when (source) {
            is FormLoadSource.Remote -> repository.getForm(source.formId)
            is FormLoadSource.Local -> Result.success(source.form)
        }
    }
}
