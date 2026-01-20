package com.example.epresensikemendesa.ui.screens.home

import com.example.epresensikemendesa.data.local.DateData

sealed interface UiState {
    object Loading: UiState
    data class Success(val data: DateData) : UiState
    data class Error(val errorMessage: String) : UiState
}