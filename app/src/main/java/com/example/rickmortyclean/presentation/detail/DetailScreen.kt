package com.example.rickmortyclean.presentation.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rickmortyclean.AppContainer

@Composable
fun DetailRoute(characterId: Int) {
    val factory = remember {
        DetailViewModelFactory(AppContainer.getCharacterUseCase)
    }
    val viewModel: DetailViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(characterId) {
        viewModel.loadCharacter(characterId)
    }

    DetailScreen(
        uiState = uiState,
        onRetry = { viewModel.loadCharacter(characterId) }
    )
}

@Composable
fun DetailScreen(
    uiState: DetailUiState,
    onRetry: () -> Unit
) {
    when {
        uiState.isLoading -> CircularProgressIndicator()

        uiState.errorMessage != null -> {
            Column {
                Text(uiState.errorMessage)
                Button(onClick = onRetry) { Text("Reintentar") }
            }
        }

        uiState.character != null -> {
            val character = uiState.character
            Column {
                Text(character.name)
                Text("Estado: ${character.status}")
                Text("Especie: ${character.species}")
                Text("Ubicación: ${character.location.name}")
            }
        }
    }
}