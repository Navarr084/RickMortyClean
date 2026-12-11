package com.example.rickmortyclean.presentation.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickmortyclean.domain.model.Character
import com.example.rickmortyclean.domain.result.AppError
import com.example.rickmortyclean.domain.result.AppResult
import com.example.rickmortyclean.domain.usecase.GetCharactersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CharactersUiState(
    val items: List<Character> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class CharactersViewModel(private val getCharacters: GetCharactersUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow(CharactersUiState())
    val uiState = _uiState.asStateFlow()
    private var currentPage = 1

    init {
        loadCharacters()
    }

    fun loadCharacters(page: Int = 1) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }
            when (val result = getCharacters(page)) {
                is AppResult.Success -> {
                    currentPage = page
                    _uiState.update {
                        it.copy(items = result.data, isLoading = false)
                    }
                }

                is AppResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.type.toMessage()
                        )
                    }
                }
            }
        }
    }

    fun loadNextPage() {
        val nextPage = currentPage + 1

        viewModelScope.launch {
            when (val result = getCharacters(nextPage)) {
                is AppResult.Success -> {
                    currentPage = nextPage
                    _uiState.update { state ->
                        state.copy(items = state.items + result.data)
                    }
                }

                is AppResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.type.toMessage()
                        )
                    }
                }
            }
        }
    }


    private fun AppError.toMessage() = when (this) {
        AppError.NETWORK -> "Sin conexión"
        AppError.NOT_FOUND -> "No encontrado"
        AppError.SERVER -> "Error del servidor"
        AppError.UNKNOWN -> "Ha ocurrido un error"
    }
}