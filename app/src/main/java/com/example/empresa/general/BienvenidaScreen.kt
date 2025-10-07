package com.example.empresa.general

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// Eliminamos kotlinx.coroutines.delay y LaunchedEffect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BienvenidaScreen(
    onContinue: () -> Unit // Función para continuar a la lista de pedidos (destino original)
) {
    // ⚠️ NOTA: Asumimos que la navegación a 'Buscar Pedido' usará también la ruta onContinue
    // o que modificarás la firma de esta función si necesitas dos callbacks distintos.

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Bienvenido a LumoraEnvios") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Menú Principal (Temporal)",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // 1. Botón LISTAR PEDIDOS
            Button(
                // ✅ Al presionar, usa el callback 'onContinue', que en tu MainActivity
                // está configurado para ir a Routes.PEDIDOS_LISTA.
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("LISTAR PEDIDOS")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Botón BUSCAR PEDIDO
            Button(
                // ⚠️ TEMPORAL: Usa el mismo callback onContinue.
                // DEBES crear una nueva ruta y un nuevo callback si 'Buscar Pedido' va a otra pantalla.
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("BUSCAR PEDIDO")
            }
        }
    }
}