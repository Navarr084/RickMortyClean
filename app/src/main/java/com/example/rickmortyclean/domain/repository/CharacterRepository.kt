package com.example.rickmortyclean.domain.repository

import com.example.rickmortyclean.domain.model.Character
import com.example.rickmortyclean.domain.result.AppResult

interface CharacterRepository {
    suspend fun getCharacters(page: Int): AppResult<List<Character>>
    suspend fun getCharacter(id: Int): AppResult<Character>
}