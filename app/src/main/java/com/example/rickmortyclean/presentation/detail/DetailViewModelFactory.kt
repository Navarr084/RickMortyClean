package com.example.rickmortyclean.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.rickmortyclean.domain.usecase.GetCharacterUseCase

class DetailViewModelFactory(
    private val useCase: GetCharacterUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return DetailViewModel(useCase) as T
    }
}