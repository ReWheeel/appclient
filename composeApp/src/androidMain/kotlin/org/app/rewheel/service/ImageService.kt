package org.app.rewheel.service

import org.app.rewheel.models.FileData

interface ImageService {
    suspend fun uploadImage(file: FileData): String
}