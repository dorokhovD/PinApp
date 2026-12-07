package com.dorox.pinapp.data.repository

import android.net.Uri
import android.util.Log
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.repository.AuthRepository
import com.dorox.pinapp.domain.repository.PostsRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.dataObjects
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject
import kotlin.collections.emptyList

class FireBasePostsRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage,
    private val authRepository: AuthRepository
) : PostsRepository {

    private val collection = firestore.collection("posts") // создание переменной для работы с коллекцией постов

    //Создание нового поста
    override suspend fun createPost(post: Post, imageUri: Uri?): Result<String> {
         return try {

             var imageUrl: String? = null

             if (imageUri != null) {
                 val uploadImageResult = uploadImage(imageUri)
                 if (uploadImageResult.isFailure) {
                     return Result.failure(uploadImageResult.exceptionOrNull()
                         ?: Exception("Ошибка при загрузке изображения"))
                 }
                 imageUrl = uploadImageResult.getOrThrow()
             }

             val docRef = collection.document() // Создание документа со сгенерированным id
             val uid = authRepository.getCurrentUserUid()
                 ?: return Result.failure(Exception("Пользователь не авторизирован"))

             val newPost  = post.copy(
                postId = docRef.id,
                userId = uid,
                imageUrl = imageUrl ?: ""

             )
             docRef.set(newPost).await() // Сохранение поста в Firestore
             Result.success(newPost.postId)
        } catch (e: Exception) {
             Result.failure(e)
        }
    }

    override suspend fun deletePost(postId: String, imageUrl: String) {
        // Удаление фото из Storage
        imageUrl.let { url ->
            if (url.isNotEmpty()) {
                try {
                    storage.getReferenceFromUrl(url)
                        .delete()
                        .await()
                } catch (e: StorageException) {
                    if (e.errorCode != StorageException.ERROR_OBJECT_NOT_FOUND) {
                        throw e
                    }
                }
            }
        }
        // Удаление записи из Firestore
        firestore.collection("posts")
            .document(postId)
            .delete()
            .await()
    }

    override suspend fun editPost(
        post: Post,
        newImageUri: Uri?,
        deleteOldImage: Boolean
    ): Result<Unit> = try {
            val docRef = collection.document(post.postId) // Создание документа со сгенерированным id

            // Получение текущего поста
            val currentPost = docRef.get().await().toObject(Post::class.java)
                ?: return Result.failure(Exception("Пост не найден"))

            // Обработка нового изображения
            val imageChanged = newImageUri != null || deleteOldImage

            val newImageUrl: String? = when {
                newImageUri != null -> uploadImage(newImageUri).getOrThrow()
                deleteOldImage -> ""
                else -> null
            }

            // Map с изменяемыми полями
            val updatesPostMap = mutableMapOf<String, Any>(
                "title" to post.title,
                "description" to post.description,
                "status" to post.status,
                "category" to post.category,
                "contact" to post.contact,
                "address" to post.address,
                "reward" to post.reward,
            )
            if (imageChanged) {
                updatesPostMap["imageUrl"] = newImageUrl ?: ""
            }

        Log.d(
            "editPost",
            "postId=[${post.postId}] " +
                    "post.imageUrl=[${post.imageUrl}] " +
                    "current.imageUrl=[${currentPost.imageUrl}] " +
                    "newImageUri=$newImageUri " +
                    "deleteOldImage=$deleteOldImage " +
                    "imageChanged=$imageChanged " +
                    "updates=$updatesPostMap"
        )

            // Обновление Firestore
            docRef.update(updatesPostMap).await()

            // Удаление старого изображения, если оно было заменено или удалено
            if (imageChanged && currentPost.imageUrl.startsWith("http")) {
                try {
                    storage.getReferenceFromUrl(currentPost.imageUrl)
                        .delete()
                        .await()
                } catch (e: Exception) {
                    Log.d("editPost", "Ошибка удаления старого фото", e)
                }
            }
            Result.success(Unit)
        } catch (e: Exception) {
        Log.e("editPost", "Ошибка", e)
            Result.failure(e)
        }


    suspend fun uploadImage(imageUri: Uri): Result<String> {
        return try {
            // Создание уникального имени для файла в Storage
            val imageRef = storage.reference.child("${UUID.randomUUID()}.jpg")

            // Загрузка файла
            imageRef.putFile(imageUri).await()

            // получение URL для скачивания
            val downloadUrl = imageRef.downloadUrl.await().toString()
            Result.success(downloadUrl)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getAllPosts(): List<Post> {
        return try {
            val snapshot = firestore.collection("posts")
                .orderBy("createdAt", Query.Direction.DESCENDING) // сортирует посты - сначала новые
                .get()
                .await()
            snapshot.toObjects(Post::class.java)
        } catch (e: Exception) {
            Log.e("FireBase", "ошибка загрузки всех постов", e)
            emptyList()
        }
    }

    // Посмотреть подробную информацию о посте
    override suspend fun getPostByPostId(postId: String) : Post {
        val docPost = collection.document(postId).get().await()

        // Выбросить исключение если поста не оказалось/удалили
        if (!docPost.exists()) {
            throw NoSuchElementException("Пост $postId не найден")
        }
        return docPost.toObject(Post::class.java)
            ?: throw IllegalStateException("Не удалось конвертировать в объект Post")
    }

    // отобразить все посты конкретного пользователя в своем профиле
     override suspend fun getPostsByUserId(userId: String?): List<Post> {
         return try {
             collection
                 .whereEqualTo("userId", userId)
                 .orderBy("createdAt", Query.Direction.DESCENDING)
                 .dataObjects<Post>()
                 .first()
         } catch(e: Exception) {
                 Log.e("FireBase", "ошибка загрузки постов по iserId", e)
                emptyList()
             }
     }
}