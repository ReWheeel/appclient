package org.app.rewheel.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.get
import io.ktor.client.request.put
import io.ktor.client.statement.bodyAsText
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import kotlinx.serialization.Serializable
import org.app.rewheel.models.User

/** Fields left as null keep their current value on the server. */
@Serializable
data class ProfileUpdate(
    val name: String? = null,
    val nickname: String? = null,
    val phone: String? = null,
    val password: String? = null,
    val photo: String? = null,
)

class UserRepository(private val client: HttpClient) {

    suspend fun me(): User = client.get("auth/me").body()

    suspend fun update(userUuid: String, update: ProfileUpdate): User =
        client.put("users/$userUuid") { jsonBody(update) }.body()

    /** Returns the public URL of the uploaded image. */
    suspend fun uploadPhoto(bytes: ByteArray, mimeType: String): String =
        client.submitFormWithBinaryData(
            url = "images/upload",
            formData = formData {
                append("image", bytes, Headers.build {
                    append(HttpHeaders.ContentType, mimeType)
                    append(HttpHeaders.ContentDisposition, "filename=\"photo\"")
                })
            }
        ).bodyAsText()
}
