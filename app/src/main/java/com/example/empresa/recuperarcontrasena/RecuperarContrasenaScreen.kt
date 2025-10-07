package com.example.empresa.ui.recuperarcontrasena

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel // ✅ Usamos Hilt
import kotlinx.coroutines.launch

// ⚠️ Debes asegurarte de que RecuperarContrasenaViewModel existe y está anotado con @HiltViewModel

@Composable
fun RecuperarContrasenaScreen(
    // ✅ CORREGIDO: Recibe el callback de navegación
    onGoBack: () -> Unit,
    // ✅ CORREGIDO: Usa Hilt para inyectar el ViewModel
    viewModel: RecuperarContrasenaViewModel = hiltViewModel()
) {
    val view = LocalView.current
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ... (Tu UI de Texto y OutlinedTextField)

        OutlinedTextField(
            // ⚠️ NOTA: Asumimos que viewModel.email ahora es un String o State
            value = viewModel.email,
            onValueChange = { viewModel.onEmailChange(it) },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))

        if (viewModel.mensaje.isNotEmpty()) {
            Text(
                text = viewModel.mensaje,
                color = if (viewModel.mensaje.contains("encontrado")) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .semantics { liveRegion = LiveRegionMode.Assertive }
            )
        }

        Button(
            onClick = {
                viewModel.enviarInstrucciones()
                coroutineScope.launch {
                    view.announceForAccessibility("Se ha intentado enviar las instrucciones de recuperación.")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "Botón para enviar instrucciones de recuperación de contraseña" }
        ) {
            Text("Enviar")
        }
        Spacer(modifier = Modifier.height(8.dp))
        TextButton(
            // ✅ CORREGIDO: Llama al callback de navegación. NavGraph decide si es popBackStack o navigate.
            onClick = onGoBack,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "Botón para cancelar y volver a la pantalla anterior" }
        ) {
            Text("Cancelar")
        }
    }
}