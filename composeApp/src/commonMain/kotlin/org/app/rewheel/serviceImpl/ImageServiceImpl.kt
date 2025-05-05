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

class ImageServiceImpl(private val client: HttpClient) : ImageService {
    override suspend fun uploadImage(fileData: FileData): String {
        val response = client.submitFormWithBinaryData(
            url = "${ApiConfig.BASE_URL}/images/upload",
            formData = formData {
                append("image", fileData.bytes, Headers.build {
                    append(HttpHeaders.ContentDisposition, "filename=\"${fileData.name}\"")
                    append(HttpHeaders.ContentType, fileData.mimeType)
                })
            }
        ) {
            headers.append(HttpHeaders.Authorization, "Bearer ${TokenStorage.getToken() ?: ""}")
        }
        return response.bodyAsText()
    }
}
