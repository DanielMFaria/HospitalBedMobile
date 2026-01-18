package com.example.hospitalbedmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.hospitalbedmobile.ui.LeitoUiState
import com.example.hospitalbedmobile.ui.LeitoViewModel
import com.example.hospitalbedmobile.ui.theme.HospitalBedMobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel: LeitoViewModel by viewModels()

        setContent {
            HospitalBedMobileTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LeitoScreen(viewModel, Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LeitoScreen(viewModel: LeitoViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.uiState.collectAsState()

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Monitoramento de Leitos", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        when (val uiState = state) {
            is LeitoUiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            }
            is LeitoUiState.Success -> {
                ListaDeLeitos(uiState.leitos)
                Button(onClick = { viewModel.carregarLeitos() }) {
                    Text("Tentar Novamente")
                }
            }
            is LeitoUiState.Error -> {
                Text(text = "❌ ${uiState.message}", color = Color.Red)
                Button(onClick = { viewModel.carregarLeitos() }) {
                    Text("Tentar Novamente")
                }
            }
        }
    }
}

@Composable
fun ListaDeLeitos(leitos: List<com.example.hospitalbedmobile.data.remote.LeitoResponse>) {
    LazyColumn {
        items(leitos) { leito ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (leito.status == "LIVRE") Color(0xFFE7F3E7) else Color(0xFFFFEBEB)
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "🏥 ${leito.codigo}", style = MaterialTheme.typography.titleMedium)
                    Text(text = "Status: ${leito.status}")
                    if (leito.pacienteAtual != null) {
                        Text(text = "Paciente: ${leito.pacienteAtual}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}