package org.app.rewheel.usescase

import org.app.rewheel.models.FileData
import org.app.rewheel.service.ImageService

class ImageUseCase(private val imageService: ImageService) {

    suspend fun uploadImage(fileData: FileData): Result<String> {
        return try {
            val imageUrl = imageService.uploadImage(fileData)
            Result.success(imageUrl)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
