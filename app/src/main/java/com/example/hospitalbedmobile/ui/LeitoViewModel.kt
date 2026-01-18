package com.example.hospitalbedmobile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hospitalbedmobile.data.remote.LeitoApiService
import com.example.hospitalbedmobile.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LeitoViewModel(
    private val apiService: LeitoApiService = RetrofitClient.apiService
) : ViewModel() {

    // O estado começa como "Carregando"
    private val _uiState = MutableStateFlow<LeitoUiState>(LeitoUiState.Loading)
    val uiState: StateFlow<LeitoUiState> = _uiState.asStateFlow()

    init {
        carregarLeitos()
    }

    fun carregarLeitos() {
        viewModelScope.launch {
            _uiState.value = LeitoUiState.Loading
            try {
                val leitos = apiService.getLeitos()
                _uiState.value = LeitoUiState.Success(leitos)
            } catch (e: Exception) {
                _uiState.value = LeitoUiState.Error("Erro: ${e.message}")
            }
        }
    }
}