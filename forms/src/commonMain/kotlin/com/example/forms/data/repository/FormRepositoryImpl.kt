package com.example.forms.data.repository

import com.example.forms.data.mapper.AnswerMapper.toDto
import com.example.forms.data.mapper.FormMapper.toDomain
import com.example.forms.data.remote.FormsApiService
import com.example.forms.data.remote.dto.FormResponseDto
import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Form
import com.example.forms.domain.model.FormError
import com.example.forms.domain.model.FormException
import com.example.forms.domain.model.FormSubmissionReceipt
import com.example.forms.domain.repository.FormRepository
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.http.HttpStatusCode
import kotlin.time.Clock

class FormRepositoryImpl(
    private val apiService: FormsApiService
) : FormRepository {

    override suspend fun getForm(formId: String): Result<Form> {
        return try {
            val dto = apiService.getForm(formId)
            Result.success(dto.toDomain())
        } catch (e: ClientRequestException) {
            val error = when (e.response.status) {
                HttpStatusCode.NotFound -> FormError.NotFound(formId)
                else -> FormError.ServerError(e.response.status.value)
            }
            Result.failure(FormException(error))
        } catch (e: ServerResponseException) {
            Result.failure(FormException(FormError.ServerError(e.response.status.value)))
        } catch (e: Exception) {
            Result.failure(FormException(FormError.NetworkError(e.message ?: "Network error")))
        }
    }

    override suspend fun submitForm(
        formId: String,
        formVersion: Int,
        answers: List<Answer>
    ): Result<FormSubmissionReceipt> {
        return try {
            val body = FormResponseDto(
                formId = formId,
                formVersion = formVersion,
                submittedAt = Clock.System.now().toString(),
                answers = answers.map { it.toDto() }
            )
            val receiptDto = apiService.submitForm(formId, body)
            Result.success(receiptDto.toDomain())
        } catch (e: ClientRequestException) {
            Result.failure(FormException(FormError.ServerError(e.response.status.value)))
        } catch (e: ServerResponseException) {
            Result.failure(FormException(FormError.ServerError(e.response.status.value)))
        } catch (e: Exception) {
            Result.failure(FormException(FormError.NetworkError(e.message ?: "Network error")))
        }
    }
}
