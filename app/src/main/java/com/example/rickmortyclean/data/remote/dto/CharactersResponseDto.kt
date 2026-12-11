package com.example.rickmortyclean.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CharactersResponseDto(
    @SerializedName("info") val info: InfoDto,
    @SerializedName("results") val results: List<CharacterDto>
)

data class InfoDto(val count: Int, val pages: Int, val next: String?, val prev: String?)
