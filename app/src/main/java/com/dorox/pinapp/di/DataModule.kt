package com.dorox.pinapp.di

import android.content.Context
import com.dorox.pinapp.data.remote.AddressApiService
import com.dorox.pinapp.data.repository.AddressRepositoryImpl
import com.dorox.pinapp.data.repository.CityRepositoryImpl
import com.dorox.pinapp.data.repository.FireBaseAuthRepository
import com.dorox.pinapp.data.repository.FireBasePostsRepository
import com.dorox.pinapp.domain.repository.AddressRepository
import com.dorox.pinapp.domain.repository.AuthRepository
import com.dorox.pinapp.domain.repository.CityRepository
import com.dorox.pinapp.domain.repository.PostsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Binds
    @Singleton
    fun bindPostsRepository(impl: FireBasePostsRepository) : PostsRepository

    @Binds
    @Singleton
    fun bindAuthRepository(impl: FireBaseAuthRepository) : AuthRepository

    @Binds
    @Singleton
    fun provideCityRepository(impl: CityRepositoryImpl) : CityRepository

    @Binds
    @Singleton
    fun provideAddressRepository(impl: AddressRepositoryImpl) : AddressRepository

    companion object {

        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        @Provides
        @Singleton
        fun provideRetrofit(): Retrofit {
            return Retrofit.Builder()
                .baseUrl("https://suggestions.dadata.ru/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

        @Provides
        @Singleton
        fun provideApiService(retrofit: Retrofit): AddressApiService {
            return retrofit.create()
        }
    }
}
