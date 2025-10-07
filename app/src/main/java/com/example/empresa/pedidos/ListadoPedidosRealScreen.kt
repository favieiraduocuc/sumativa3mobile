package com.example.empresa.pedidos

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.empresa.model.Pedido

// Importaciones para el ViewModel y UiState (asegúrate de que estas rutas son correctas)
// import com.example.empresa.pedidos.ListadoPedidosViewModel
// import com.example.empresa.pedidos.ListadoPedidosUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListadoPedidosRealScreen(
    // ⚠️ CRÍTICO: Asegúrate de que este ViewModel está en modo de depuración (consulta global)
    viewModel: ListadoPedidosViewModel = hiltViewModel(),
    onPedidoClick: (String) -> Unit // Para navegar al detalle del pedido
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Mis Pedidos") }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            when {
                uiState.isLoading -> CircularProgressIndicator()
                uiState.pedidos.isEmpty() -> Text("No tienes pedidos registrados.")
                else -> PedidosList(
                    pedidos = uiState.pedidos,
                    onItemClick = onPedidoClick
                )
            }
        }
    }
}

@Composable
fun PedidosList(
    pedidos: List<Pedido>,
    onItemClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(pedidos) { pedido ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clickable { onItemClick(pedido.codigoSeguimiento) }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Código: ${pedido.codigoSeguimiento}", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Estado: ${pedido.estado}", style = MaterialTheme.typography.bodyMedium)
                    Text(text = "Descripción: ${pedido.descripcion}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}