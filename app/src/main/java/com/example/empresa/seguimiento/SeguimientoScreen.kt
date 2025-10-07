package com.example.empresa.seguimiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState // ⬅️ IMPORTACIÓN AGREGADA
import androidx.compose.runtime.getValue    // ⬅️ IMPORTACIÓN AGREGADA
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.empresa.model.Pedido
import androidx.compose.material3.ExperimentalMaterial3Api

// ✅ AÑADIMOS LA ANOTACIÓN @OptIn PARA ELIMINAR LA ADVERTENCIA EXPERIMENTAL
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeguimientoPedidoScreen(
    viewModel: SeguimientoViewModel = hiltViewModel()
) {
    // ⚠️ CORRECCIÓN CLAVE: Usar 'by' y 'collectAsState()' para observar el Flow
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Seguimiento del Envío") }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            when {
                // ✅ Acceso corregido a las propiedades
                uiState.isLoading -> CircularProgressIndicator()
                uiState.error != null -> Text( // Usamos 'error' basado en tu ViewModel
                    text = uiState.error!!, // Usamos !! porque ya verificamos que no es null
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.titleMedium
                )
                uiState.pedido != null -> DetallePedido(pedido = uiState.pedido!!) // Usamos !!
                // Caso adicional para cuando no hay resultados (busquedaVacia)
                uiState.busquedaVacia -> Text(
                    text = "No se encontró el pedido.",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
fun DetallePedido(pedido: Pedido) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        Text("Detalles del Pedido", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(bottom = 16.dp))

        // Código de Seguimiento
        DetalleFila(titulo = "Código", valor = pedido.codigoSeguimiento)

        // Descripción
        DetalleFila(titulo = "Descripción", valor = pedido.descripcion)

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        // Estado Actual (Clave para el seguimiento)
        Text("Estado Actual", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Text(
                text = pedido.estado,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}

@Composable
fun DetalleFila(titulo: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(titulo, style = MaterialTheme.typography.bodyLarge)
        Text(valor, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}