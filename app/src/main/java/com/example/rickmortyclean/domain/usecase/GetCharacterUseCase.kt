package com.example.rickmortyclean.domain.usecase

import com.example.rickmortyclean.domain.repository.CharacterRepository

class GetCharacterUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke(id: Int) = repository.getCharacter(id)
}