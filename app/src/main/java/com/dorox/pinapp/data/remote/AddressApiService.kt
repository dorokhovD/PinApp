package com.dorox.pinapp.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface AddressApiService {

    @POST("suggestions/api/4_1/rs/suggest/address")
    suspend fun suggestAddress(
        @Header("Authorization") token: String,
        @Body request : DaDataRequest
    ): DaDataResponse
}

// Модель запроса
data class DaDataRequest(
    val query: String,
    val count: Int = 10
)

// Модель ответа
data class DaDataResponse(
    val suggestions: List<Suggestion>
)

data class Suggestion(
    val value: String,
    val unrestricted_value: String
)