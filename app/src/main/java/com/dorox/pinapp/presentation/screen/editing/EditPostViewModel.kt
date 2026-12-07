package com.dorox.pinapp.presentation.screen.editing

import android.net.Uri
import androidx.core.net.toUri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dorox.pinapp.data.remote.Suggestion
import com.dorox.pinapp.domain.entity.Category
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.entity.Status
import com.dorox.pinapp.domain.usecase.CreatePostUseCase
import com.dorox.pinapp.domain.usecase.EditPostUseCase
import com.dorox.pinapp.domain.usecase.GetPostDetailsUseCase
import com.dorox.pinapp.domain.usecase.GetSuggestionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class EditPostViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val editPostUseCase: EditPostUseCase,
    private val getSuggestionUseCase: GetSuggestionUseCase,
    private val getPostDetailsUseCase: GetPostDetailsUseCase
)  : ViewModel() {

    private val _state = MutableStateFlow<EditPostState>(EditPostState.Initial)
    val state = _state.asStateFlow()

    private val postId: String = checkNotNull(savedStateHandle["postId"])

    private val _suggestionsState = MutableStateFlow<List<Suggestion>>(emptyList())
    val suggestionsState = _suggestionsState.asStateFlow()

    private var suggestJob: Job? = null

    init {
        loadPost()
    }

    private fun loadPost() {
        viewModelScope.launch {
            _state.value = EditPostState.Initial
            _state.value = try {
                val post = getPostDetailsUseCase(postId = postId)
                EditPostState.Editing(
                    post = post,
                    initialImageUrl = post.imageUrl,
                    newImageUri = null,
                    imageDeleted = false
                )
            } catch (e: CancellationException)  {
                throw e
            } catch (e: Exception) {
                EditPostState.Error(e.message ?: "Ошибка загрузки поста")
            }
        }
    }

    private fun savePost(state: EditPostState.Editing) {
        viewModelScope.launch {
            // Меняет статус загрузки на true и сбрасывает ошибку
            _state.update { prevState ->
                if (prevState is EditPostState.Editing) {
                    prevState.copy(
                        isLoading = true,
                        error = null
                    )
                } else {
                    prevState
                }
            }

            val result = editPostUseCase(
                post = state.post,
                newImageUri = state.newImageUri,
                deleteOldImage = state.imageDeleted
            )
            _state.update { prevState ->
                if (result.isSuccess) {
                    EditPostState.Finished
                } else {
                    val error = result.exceptionOrNull()?.message ?: "Ошибка при сохранении"
                    if (prevState is EditPostState.Editing) {
                        prevState.copy(
                            isLoading = false,
                            error = error
                        )
                    } else {
                        prevState
                    }
                }
            }
        }
    }

    fun processCommand(command: EditPostCommand) {
        when(command) {
            EditPostCommand.Back -> {
                _state.update {
                    EditPostState.Finished
                }
            }

            is EditPostCommand.AddImage -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        prevState.copy(
                            newImageUri = command.uri,
                            imageDeleted = false,
                            error = null
                        )
                    } else {
                        prevState
                    }
                }
            }

            is EditPostCommand.DeleteImage -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        prevState.copy(
                            imageDeleted = true,
                            newImageUri = null,
                            error = null
                        )
                    } else {
                        prevState
                    }
                }
            }

            is EditPostCommand.InputAddress -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(address = command.address)
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }
                }
                suggestJob?.cancel()

                if (command.address.length < 2) {
                    _suggestionsState.value = emptyList()
                    return
                }

                suggestJob = viewModelScope.launch {
                    delay(300.milliseconds)
                    val result = getSuggestionUseCase(query = command.address)
                    _suggestionsState.value = result
                }
            }

            is EditPostCommand.SelectAddress -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(address = command.address)
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }
                }
                suggestJob?.cancel()
                _suggestionsState.value = emptyList()
            }

            is EditPostCommand.InputDescription -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(description = command.description)
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }
                }
            }
            is EditPostCommand.InputContact -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(contact = command.contact)
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }
                }
            }
            is EditPostCommand.InputTitle -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(title = command.title)
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }
                }
            }

            is EditPostCommand.SelectCategory -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(category = command.category.text)
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }
                }
            }
            is EditPostCommand.SelectStatus -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(status = command.status.text)
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }
                }
            }

            is EditPostCommand.InputReward -> {
                _state.update { prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(reward = command.reward)
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }

                }
            }
            EditPostCommand.Save -> {
                val currentState = _state.value

                // Если текущий стейт не Editing - вернуться
                if (currentState !is EditPostState.Editing) return

                // Если статус загрузки true - вернуться
                if (currentState.isLoading) return
                savePost(currentState)
            }

            EditPostCommand.ClearAddress -> {
                _state.update {prevState ->
                    if (prevState is EditPostState.Editing) {
                        val newPost = prevState.post.copy(address = "")
                        prevState.copy(post = newPost)
                    } else {
                        prevState
                    }
                }
                suggestJob?.cancel()
                _suggestionsState.value = emptyList()
            }

        }
    }

}

sealed interface EditPostCommand {

    data class SelectStatus(val status: Status) : EditPostCommand

    data class SelectCategory(val category: Category) : EditPostCommand

    data class InputTitle(val title: String) : EditPostCommand

    data class InputDescription(val description: String) : EditPostCommand

    data class InputContact(val contact: String) : EditPostCommand

    data class InputAddress(val address: String) : EditPostCommand

    data class SelectAddress(val address: String) : EditPostCommand

    data object ClearAddress : EditPostCommand

    data class AddImage(val uri: Uri) : EditPostCommand

    data class InputReward(val reward: String) : EditPostCommand

    data object DeleteImage : EditPostCommand

    data object Save : EditPostCommand

    data object Back : EditPostCommand

}

sealed interface EditPostState {

    data object Initial: EditPostState

    data class Editing(
        val post: Post,
        val initialImageUrl: String,
        val newImageUri: Uri? = null,
        val imageDeleted: Boolean = false,
        val isLoading: Boolean = false,
        val error: String? = null
    ) : EditPostState {

        val isSaveEnable: Boolean
            get() = post.title.isNotBlank() &&
                    post.status.isNotBlank() &&
                    post.category.isNotBlank() &&
                    post.contact.isNotBlank() &&
                    post.address.isNotBlank()
    }
    data class Error(val message: String) : EditPostState
    data object Finished : EditPostState
}

