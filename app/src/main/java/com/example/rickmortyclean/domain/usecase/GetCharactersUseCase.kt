package com.example.rickmortyclean.domain.usecase

import com.example.rickmortyclean.domain.repository.CharacterRepository

class GetCharactersUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke(page: Int = 1) = repository.getCharacters(page)
}

