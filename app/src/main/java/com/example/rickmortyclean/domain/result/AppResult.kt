package com.example.rickmortyclean.domain.result


enum class AppError {
    NETWORK,
    NOT_FOUND,
    SERVER,
    UNKNOWN
}

sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>
    data class Error(val type: AppError) : AppResult<Nothing>
}