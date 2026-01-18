package com.example.hospitalbedmobile.ui

import com.example.hospitalbedmobile.data.remote.LeitoResponse

sealed interface LeitoUiState {
    data object Loading : LeitoUiState
    data class Success(val leitos: List<LeitoResponse>) : LeitoUiState
    data class Error(val message: String) : LeitoUiState
}