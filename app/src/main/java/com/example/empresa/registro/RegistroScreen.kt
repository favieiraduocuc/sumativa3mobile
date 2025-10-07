package com.example.empresa.registro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material3.ExperimentalMaterial3Api // ⬅️ IMPORTACIÓN NECESARIA

// ✅ AÑADIMOS LA ANOTACIÓN @OptIn PARA ELIMINAR LA ADVERTENCIA EXPERIMENTAL
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(
    viewModel: RegistroViewModel = hiltViewModel(),
    onRegistrationSuccess: () -> Unit,
    onGoLogin: () -> Unit // Función para volver a la pantalla de Login
) {
    viewModel.onRegistrationSuccess = onRegistrationSuccess
    val uiState = viewModel.uiState

    Scaffold(
        topBar = {
            // Este componente ya no mostrará la advertencia en rojo gracias al @OptIn
            CenterAlignedTopAppBar(
                title = { Text("Registro de Usuario") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Campo Nombre
            OutlinedTextField(
                value = uiState.nombre,
                onValueChange = viewModel::updateNombre,
                label = { Text("Nombre Completo") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            )

            // Campo Email
            OutlinedTextField(
                value = uiState.email,
                onValueChange = viewModel::updateEmail,
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            )

            // Campo Contraseña
            OutlinedTextField(
                value = uiState.contrasena,
                onValueChange = viewModel::updateContrasena,
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            )

            // Botón de Registro
            Button(
                onClick = viewModel::registrarUsuario,
                enabled = !uiState.isLoading,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Text("Registrar")
                }
            }

            // Mensaje de Error
            uiState.errorMessage?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // Volver a Login
            TextButton(
                onClick = onGoLogin,
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text("¿Ya tienes cuenta? Inicia Sesión")
            }
        }
    }
}