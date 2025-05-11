package org.app.rewheel.models

data class FileData(
    val name: String,
    val mimeType: String,
    val bytes: ByteArray
)