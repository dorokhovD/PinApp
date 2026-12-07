package com.dorox.pinapp.domain.repository

import com.dorox.pinapp.data.remote.Suggestion

interface AddressRepository {

    suspend fun suggest(query: String): List<Suggestion>
}