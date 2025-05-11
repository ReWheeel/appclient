package org.app.rewheel.utils

import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

//* This function parses a list response from an HTTP request using the provided serializer.
//* For example, it can be used to parse a list of businesses from a JSON response.

suspend fun <T> parseListResponseUtil(
    response: HttpResponse,
    serializer: KSerializer<T>
): List<T> {
    val responseBody = response.bodyAsText()
    return Json.decodeFromString(
        ListSerializer(serializer),
        responseBody
    )
}