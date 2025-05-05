package org.app.rewheel.utils

import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json


//* This function parses a list of objects from the response body using the provided serializer.
//* For example, if you have a list of User objects, you can use User.serializer() to parse the response.
suspend fun <T> parseObjectResponseUtil(
    response: HttpResponse,
    serializer: KSerializer<T>
): T {
    val responseBody = response.bodyAsText()
    return Json.decodeFromString(serializer, responseBody)
}
