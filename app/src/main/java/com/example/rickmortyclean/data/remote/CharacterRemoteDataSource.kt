package com.example.rickmortyclean.data.remote

import com.example.rickmortyclean.data.remote.api.CharacterApi

class CharacterRemoteDataSource(private val api: CharacterApi) {
    suspend fun getCharacters(page: Int) = api.getCharacters(page)

    suspend fun getCharacter(id: Int) = api.getCharacter(id)
}