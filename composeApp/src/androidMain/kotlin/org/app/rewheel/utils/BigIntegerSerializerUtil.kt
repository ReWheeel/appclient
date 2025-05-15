package org.app.rewheel.utils

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.*
import kotlinx.serialization.encoding.*
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.int
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.long
import kotlinx.serialization.json.longOrNull


object BigIntegerSerializer : KSerializer<BigInteger> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("BigInteger", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: BigInteger) {
        encoder.encodeString(value.toString())
    }

    override fun deserialize(decoder: Decoder): BigInteger {
        val jsonDecoder = decoder as? JsonDecoder
            ?: throw SerializationException("Expected JsonDecoder")

        val element = jsonDecoder.decodeJsonElement()
        if (element !is JsonPrimitive)
            throw SerializationException("Expected JsonPrimitive")

        return when {
            element.isString -> BigInteger.parseString(element.content)
            element.intOrNull != null -> BigInteger.fromInt(element.int)
            element.longOrNull != null -> BigInteger.fromLong(element.long)
            else -> throw SerializationException("Cannot parse BigInteger from $element")
        }
    }
}
