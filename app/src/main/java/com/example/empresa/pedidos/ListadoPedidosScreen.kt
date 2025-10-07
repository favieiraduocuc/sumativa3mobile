package com.example.empresa.pedidos

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

// Importación necesaria para la anotación
import androidx.compose.material3.ExperimentalMaterial3Api

// Importa tu ListadoPedidosViewModel (aunque no lo usemos para el estado,
// lo mantenemos si el ViewModel tiene lógica importante)
import com.example.empresa.pedidos.ListadoPedidosViewModel

// Nota: No necesitamos ListadoPedidosUiState ni PedidosList para esta pantalla de menú.

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListadoPedidosScreen(
    // ⚠️ Mantenemos el ViewModel inyectado por si acaso
    viewModel: ListadoPedidosViewModel = hiltViewModel(),
    // Necesitas dos callbacks de navegación:
    onGoToList: () -> Unit, // Para ir a la lista completa
    onGoToSearch: () -> Unit // Para ir a la búsqueda por código
) {
    Scaffold(
        // ✅ TÍTULO AGREGADO
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Bienvenido a LumoraEnvios") }
            )
        }
    ) { paddingValues ->

        // Contenido de la pantalla: Menú de botones
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center // Centramos los botones en la pantalla
        ) {

            // ✅ BOTÓN 1: Listar Mis Pedidos
            Button(
                onClick = onGoToList, // Llamará a la navegación hacia la lista real
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Listar Mis Pedidos")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ✅ BOTÓN 2: Buscar Pedido
            Button(
                onClick = onGoToSearch, // Llamará a la navegación hacia la pantalla de búsqueda
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary // Color diferente para diferenciar
                )
            ) {
                Text("Buscar Pedido (por Código)")
            }
        }
    }
}
// Las funciones PedidosList, PedidoItem, etc., ya no son necesarias en este archivo.
// Deberás implementarlas en un nuevo Composable (ej: RealListadoScreen) que se llame desde onGoToList.