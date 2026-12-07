package com.dorox.pinapp.domain.usecase

import android.net.Uri
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.repository.PostsRepository
import javax.inject.Inject

class EditPostUseCase @Inject constructor(
    private val repository: PostsRepository
) {

    suspend operator fun invoke(post: Post, newImageUri: Uri? = null, deleteOldImage: Boolean): Result<Unit> {
       return repository.editPost(post = post, newImageUri = newImageUri, deleteOldImage = deleteOldImage)
    }
}