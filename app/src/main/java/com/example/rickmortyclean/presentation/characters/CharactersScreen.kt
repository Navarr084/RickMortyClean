package com.example.rickmortyclean.presentation.characters

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rickmortyclean.AppContainer

@Composable
fun CharactersRoute() {
    val factory = remember {
        CharactersViewModelFactory(AppContainer.getCharactersUseCase)
    }

    val viewModel: CharactersViewModel = viewModel(
        factory = factory
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CharactersScreen(
        uiState = uiState,
        onRetry = { viewModel.loadCharacters() },
        onLoadMore = { viewModel.loadNextPage() }
    )
}

@Composable
fun CharactersScreen(
    uiState: CharactersUiState,
    onRetry: () -> Unit,
    onLoadMore: () -> Unit
) {
    when {
        uiState.isLoading -> {
            CircularProgressIndicator()
        }

        uiState.errorMessage != null -> {
            Column {
                Text(uiState.errorMessage)
                Button(onClick = onRetry) {
                    Text("Reintentar")
                }
            }
        }

        else -> {
            LazyColumn {
                items(uiState.items) { character ->
                    Text(text = "${character.name} · ${character.species}")
                }
                item {
                    Button(onClick = onLoadMore) {
                        Text("Cargar más")
                    }
                }
            }
        }
    }
}
