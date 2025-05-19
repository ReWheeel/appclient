package org.app.rewheel.serviceImpl

import io.ktor.client.HttpClient
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.statement.bodyAsText
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.headers
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.models.FileData
import org.app.rewheel.service.ImageService
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.utils.handleResponseUtil

class ImageServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage,
) : ImageService {
    override suspend fun uploadImage(fileData: FileData): String {
        if (fileData.bytes.isEmpty()) {
            throw IllegalArgumentException("File data is empty. Please provide a valid file.")
        }

        val token = tokenStorage.getToken()
        if (token == null) {
            throw IllegalStateException("Token is null")
        }

        val response = client.submitFormWithBinaryData(
            url = "${ApiConfig.BASE_URL}/images/upload",
            formData = formData {
                append("image", fileData.bytes, Headers.build {
                    append(HttpHeaders.ContentDisposition, "filename=\"${fileData.name}\"")
                    append(HttpHeaders.ContentType, fileData.mimeType)
                })
            }
        ) {
            headers.append(HttpHeaders.Authorization, "Bearer $token")
        }
        handleResponseUtil(response)
        return response.bodyAsText()
    }
}
