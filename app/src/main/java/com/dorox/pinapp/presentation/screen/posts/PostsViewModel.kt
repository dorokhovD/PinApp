package com.dorox.pinapp.presentation.screen.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dorox.pinapp.data.repository.CityRepositoryImpl
import com.dorox.pinapp.domain.entity.Category
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.entity.Status
import com.dorox.pinapp.domain.usecase.GetAllPostsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.filter
import kotlin.text.category

@HiltViewModel
class PostsViewModel @Inject constructor(
    private val getAllPostsUseCase: GetAllPostsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PostsState())
    val state = _state.asStateFlow()

    private val query = MutableStateFlow("")

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()



    init {
        loadPosts()
    }


    // Загрузка всех постов из БД Firebase
    private fun loadPosts() {
        viewModelScope.launch {
            if (_state.value.posts.isEmpty()) {
                _state.update {
                    it.copy(isLoading = true)
                }
            }
            try {
                val posts = getAllPostsUseCase()
                _state.update {
                    it.copy(
                        posts = posts,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Ошибка загрузки"
                    )
                }
            }
        }
    }

    fun refreshPosts() {
        viewModelScope.launch {
            _isRefreshing.value = true
            try {
                val posts = getAllPostsUseCase()
                _state.update {
                    it.copy(
                        posts = posts,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        error = e.message ?: "Ошибка обновления"
                    )
                }
            } finally {
                _isRefreshing.value = false
            }
        }
    }


    fun processCommand(command: PostsCommand) {
        when (command) {
            is PostsCommand.InputSearchQuery ->
                viewModelScope.launch {
                    _state.update {
                        it.copy(query = command.query)
                    }
                }

            is PostsCommand.SelectCategory ->
                viewModelScope.launch {
                    _state.update {
                        it.copy(selectedCategory = command.category)
                    }
                }

            is PostsCommand.SelectStatus ->
                viewModelScope.launch {
                    _state.update {
                        it.copy(selectedStatus = command.status)
                    }
                }

            is PostsCommand.SelectCity -> {
                _state.update {
                    it.copy(selectedCity = command.city)
                }
            }

            PostsCommand.ClearCity -> {
                _state.update {
                    it.copy(selectedCity = null)
                }
            }

            PostsCommand.ClearQuery -> {
                _state.update {
                    it.copy(query = "")
                }
            }

            PostsCommand.ClearCategory -> {
                _state.update {
                    it.copy(selectedCategory = Category.NOT_SELECTED)
                }
            }

            PostsCommand.ClearStatus -> {
                _state.update {
                    it.copy(selectedStatus = Status.NOT_SELECTED)
                }
            }

            PostsCommand.RefreshPosts -> {
                refreshPosts()
            }
        }
    }
}

sealed interface PostsCommand {

    data class InputSearchQuery(val query: String) : PostsCommand
    data class SelectCategory(val category: Category) : PostsCommand
    data class SelectStatus(val status: Status): PostsCommand
    data class SelectCity(val city: String): PostsCommand
    data object RefreshPosts : PostsCommand
    data object ClearCity: PostsCommand
    data object ClearQuery: PostsCommand
    data object ClearCategory: PostsCommand
    data object ClearStatus: PostsCommand
}

data class PostsState(
    val query: String = "",
    val selectedCategory: Category = Category.NOT_SELECTED,
    val selectedStatus: Status = Status.NOT_SELECTED,
    val selectedCity: String? = null,
    val posts: List<Post> = emptyList(),
    val error: String? = null,
    val isLoading: Boolean = false
) {

    val cityDisplayText: String
        get() = selectedCity?.substringBefore(",")?.trim().orEmpty().ifBlank { "Регион" }

    val isCitySelected: Boolean
        get() = selectedCity != null

    val categoryDisplayText: String
        get() = selectedCategory.text.ifBlank{ "Категория" }

    val isCategorySelected: Boolean
        get() = selectedCategory != Category.NOT_SELECTED

    val statusDisplayText: String
        get() = selectedStatus.text.ifBlank { "Статус" }

    val isStatusSelected: Boolean
        get() = selectedStatus != Status.NOT_SELECTED

    val filteredPosts: List<Post>
        get() {
            val cityMarker = selectedCity
                ?.substringBeforeLast(",")
                ?.trim()
                ?.takeIf { it.isNotBlank() }

            return posts.filter { post ->
                val equalQuery = query.isBlank() ||
                    post.title.contains(query, ignoreCase = true)

                val equalCity = cityMarker == null ||
                    post.address.contains(cityMarker, ignoreCase = true)

                val equalCategory = selectedCategory == Category.NOT_SELECTED ||
                        post.category == selectedCategory.text

                val equalStatus = selectedStatus == Status.NOT_SELECTED ||
                        post.status == selectedStatus.text

                equalQuery && equalCity && equalCategory && equalStatus
            }
        }

}
