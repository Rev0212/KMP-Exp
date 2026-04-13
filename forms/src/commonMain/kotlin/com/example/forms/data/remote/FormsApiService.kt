package com.example.forms.data.remote

import com.example.forms.data.remote.dto.FormConfigDto
import com.example.forms.data.remote.dto.FormResponseDto
import com.example.forms.data.remote.dto.FormSubmissionReceiptDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class FormsApiService(
    private val httpClient: HttpClient,
    private val networkConfig: FormsNetworkConfig
) {
    suspend fun getForm(formId: String): FormConfigDto {
        return httpClient
            .get("${networkConfig.baseUrl}/forms/$formId")
            .body()
    }

    suspend fun submitForm(formId: String, body: FormResponseDto): FormSubmissionReceiptDto {
        return httpClient
            .post("${networkConfig.baseUrl}/forms/$formId/responses") {
                contentType(ContentType.Application.Json)
                setBody(body)
            }
            .body()
    }
}
