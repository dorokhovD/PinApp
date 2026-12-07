package com.dorox.pinapp.domain.usecase

import com.dorox.pinapp.data.remote.Suggestion
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.repository.AddressRepository
import com.dorox.pinapp.domain.repository.PostsRepository
import javax.inject.Inject

class GetSuggestionUseCase @Inject constructor(
    private val repository: AddressRepository
) {

    suspend operator fun invoke(query: String): List<Suggestion> {
       return repository.suggest(query = query)
    }
}