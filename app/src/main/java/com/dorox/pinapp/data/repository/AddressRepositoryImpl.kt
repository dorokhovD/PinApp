package com.dorox.pinapp.data.repository


import android.util.Log
import com.dorox.pinapp.BuildConfig
import com.dorox.pinapp.data.remote.AddressApiService
import com.dorox.pinapp.data.remote.DaDataRequest
import com.dorox.pinapp.data.remote.Suggestion
import com.dorox.pinapp.domain.repository.AddressRepository
import javax.inject.Inject


class AddressRepositoryImpl @Inject constructor(
    private val api: AddressApiService
): AddressRepository {
    override suspend fun getAddresses(query: String): List<Suggestion> {
        val token = "Token ${BuildConfig.ADDRESS_API_KEY}"

        val result = api.suggestAddress(token = token, request = DaDataRequest(query))
        Log.d("DaData", "query=$query, suggestion.size=${result.suggestions.size}")
        return result.suggestions
    }
}