package com.example.hospitalbedmobile.ui

import com.example.hospitalbedmobile.MainDispatcherRule
import com.example.hospitalbedmobile.data.remote.LeitoApiService
import com.example.hospitalbedmobile.data.remote.LeitoResponse
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class LeitoViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val apiService: LeitoApiService = mockk()
    private lateinit var viewModel: LeitoViewModel

    @Test
    fun deveCarregarListaLeitosSucesso() = runTest {
        // 1. Cenário (Given)
        val leitosFakes = listOf(
            LeitoResponse(1, "UTI-01", "LIVRE", null),
            LeitoResponse(2, "UTI-02", "OCUPADO", "Joao")
        )

        coEvery { apiService.getLeitos() } returns leitosFakes

        viewModel = LeitoViewModel(apiService)

        // 2. Ação (When)
        viewModel.carregarLeitos()

        // 3. Verificação (Then)
        val estadoAtual = viewModel.uiState.value

        assertTrue("O estado deveria ser Success", estadoAtual is LeitoUiState.Success)

        val listaCarregada = (estadoAtual as LeitoUiState.Success).leitos

        assertEquals(2, listaCarregada.size)
        assertEquals("UTI-01", listaCarregada[0].codigo)
    }
}