package com.dorox.pinapp.domain.usecase

import com.dorox.pinapp.data.remote.Suggestion
import com.dorox.pinapp.domain.repository.AddressRepository
import javax.inject.Inject

class GetAddressesUseCase @Inject constructor(
    private val repository: AddressRepository
) {

    suspend operator fun invoke(query: String): List<Suggestion> {
       return repository.getAddresses(query = query)
    }
}