package org.app.rewheel.utils

import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.runBlocking
import org.app.rewheel.errors.*

//* This function handles the HTTP response status codes and throws appropriate exceptions based on the status code.
//* For example, if the status code is 400, it throws BadRequestException.
fun handleResponseUtil(response: HttpResponse) {
    val statusCode = response.status.value

    val errorBody = runBlocking { response.bodyAsText() }
    println("🔴 Error HTTP $statusCode: $errorBody")
    when (response.status.value) {
        in 200..299 -> return
        400 -> throw BadRequestException()
        401 -> throw UnauthorizedException()
        403 -> throw ForbiddenException()
        404 -> throw ResourceNotFoundException()
        409 -> throw ConflictException()
        422 -> throw ValidationException()
        500 -> throw InternalServerException()
        503 -> throw ServiceUnavailableException()
        else -> throw UnknownApiException("Unexpected status: ${response.status.value}")
    }
}