package com.example.empresa.seguimiento

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.empresa.model.Pedido

// Suponiendo que tienes un ViewModel para la búsqueda, ej: SeguimientoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuscarPedidoScreen(
    viewModel: SeguimientoViewModel = hiltViewModel(),
    onGoToDetail: (String) -> Unit // Para ir a la pantalla de detalle/resultado
) {
    val codigo by viewModel.codigoInput.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Buscar Pedido") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Campo de Texto para el código de seguimiento
            OutlinedTextField(
                value = codigo,
                onValueChange = viewModel::updateCodigo,
                label = { Text("Código de Seguimiento") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Botón de Búsqueda
            Button(
                onClick = { viewModel.buscarPedido() },
                enabled = codigo.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Buscar")
            }

            Spacer(modifier = Modifier.height(32.dp))

            // ------------------ Resultado de la Búsqueda ------------------
            when {
                uiState.isLoading -> CircularProgressIndicator()
                uiState.error != null -> Text("Error: ${uiState.error}", color = MaterialTheme.colorScheme.error)
                uiState.pedido != null -> {
                    // Muestra el resultado y un botón para ver el detalle
                    PedidoResultCard(uiState.pedido!!, onGoToDetail)
                }
                uiState.busquedaVacia -> Text("No se encontró ningún pedido con ese código.")
            }
        }
    }
}

@Composable
fun PedidoResultCard(pedido: Pedido, onGoToDetail: (String) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onGoToDetail(pedido.codigoSeguimiento) }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Encontrado:", style = MaterialTheme.typography.titleMedium)
            Text("Código: ${pedido.codigoSeguimiento}")
            Text("Estado: ${pedido.estado}")
        }
    }
}