package com.example.rickmortyclean.data.remote.dto

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val image: String,
    val location: LocationDto
)

data class LocationDto(val name: String, val url: String)
