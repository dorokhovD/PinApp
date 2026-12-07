package com.dorox.pinapp.presentation.screen.post_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.usecase.GetPostDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostDetailsViewModel @Inject constructor(
    private val getPostDetailsUseCase: GetPostDetailsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PostDetailsState())
    val state = _state.asStateFlow()

    fun loadPostDetails(postId: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    isLoaded = false,
                    error = null
                )
            }
            try {
                val post = getPostDetailsUseCase(postId = postId)
                _state.update {
                    it.copy(
                        post = post,
                        isLoading = false,
                        isLoaded = true
                    )
                }
            } catch (e: NoSuchElementException) {
                _state.update {
                    it.copy(
                        post = Post(),
                        isLoading = false,
                        isLoaded = false,
                        error = "Объявление не найдено или было удалено",

                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        isLoaded = false,
                        error = e.message ?: "Неизвестная ошибка"
                    )
                }
            }
        }
    }

    fun clearError() {
        _state.update {
            it.copy(
                error = null
            )
        }
    }

    fun clearPostDetails() {
        _state.value = PostDetailsState()
    }
}


data class PostDetailsState(
    val post: Post = Post(),
    val isLoading: Boolean = false,
    val isLoaded: Boolean = false,
    val error: String? = null
)

