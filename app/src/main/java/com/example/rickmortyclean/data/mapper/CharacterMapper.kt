package com.example.rickmortyclean.data.mapper

import com.example.rickmortyclean.data.remote.dto.CharacterDto
import com.example.rickmortyclean.domain.model.Character
import com.example.rickmortyclean.domain.model.CharacterLocation

fun CharacterDto.toDomain(): Character = Character(
    id = id,
    name = name,
    status = status,
    species = species,
    image = image,
    location = CharacterLocation(name = location.name)
)