package com.example.rickmortyclean

import com.example.rickmortyclean.data.remote.CharacterRemoteDataSource
import com.example.rickmortyclean.data.remote.api.CharacterApi
import com.example.rickmortyclean.data.repository.CharacterRepositoryImpl
import com.example.rickmortyclean.domain.repository.CharacterRepository
import com.example.rickmortyclean.domain.usecase.GetCharacterUseCase
import com.example.rickmortyclean.domain.usecase.GetCharactersUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

object AppContainer {
    private const val BASE_URL =
        "https://rickandmortyapi.com/api/"
    private val logger = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val client = OkHttpClient.Builder().addInterceptor(logger).build()
    private val retrofit = Retrofit.Builder().baseUrl(BASE_URL).client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    private val api: CharacterApi = retrofit.create(CharacterApi::class.java)
    private val remote = CharacterRemoteDataSource(api)
    private val repository: CharacterRepository = CharacterRepositoryImpl(remote)
    val getCharactersUseCase = GetCharactersUseCase(repository)
    val getCharacterUseCase = GetCharacterUseCase(repository)
}