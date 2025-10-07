package com.example.empresa.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
// Asegúrate de que esta ruta sea correcta para acceder a tus recursos (Archivo R)
import com.example.empresa.R

// Supuesto: LoginViewModel debe existir en tu paquete 'com.example.empresa.login'

/**
 * Pantalla de Ingreso (Login) de la aplicación.
 * * @param viewModel El ViewModel que maneja la lógica de login.
 * @param onLoginSuccess Callback que se llama cuando el ingreso es exitoso para navegar.
 * @param onGoRegister Callback para navegar a la pantalla de Registro.
 * @param onGoRecoverPassword Callback para navegar a la pantalla de Recuperar Contraseña.
 */
@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLoginSuccess: () -> Unit,
    onGoRegister: () -> Unit,
    onGoRecoverPassword: () -> Unit
) {
    // 1. Estado de la interfaz de usuario (recogido del ViewModel)
    val uiState by viewModel.uiState.collectAsState()

    // 2. Efecto para manejar la navegación tras un ingreso exitoso
    LaunchedEffect(uiState.isLoggedIn) {
        if (uiState.isLoggedIn) {
            onLoginSuccess() // Navega a la pantalla principal
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
                // Ajusta el contenido cuando aparece el teclado
                .imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // ------------------------------------
            // 1. IMAGEN DE BIENVENIDA (LOGO PRINCIPAL: logo_lumora.png)
            // ------------------------------------
            Image(
                // Referencia al archivo logo_lumora.png
                painter = painterResource(id = R.drawable.logo_lumora),
                contentDescription = "Logo de Lumora Envíos",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 16.dp)
            )

            Text(
                text = "Ingresar a Empresa",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // ------------------------------------
            // 2. WIDGET DE PROMOCIONES (Usando ic_promo_rocket.png)
            // ------------------------------------
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        // Referencia al archivo ic_promo_rocket.png
                        painter = painterResource(id = R.drawable.ic_promo_rocket),
                        contentDescription = "Icono de Promoción",
                        modifier = Modifier.size(28.dp).padding(end = 8.dp)
                    )
                    Column {
                        Text(
                            text = "¡Promo del Mes en Lumora!",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "Obtén 10% de descuento en tu primer envío. ¡Regístrate ahora!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
            // ------------------------------------

            // --- Campo de Usuario ---
            OutlinedTextField(
                value = uiState.username,
                onValueChange = viewModel::onUsernameChange,
                label = { Text("Usuario") },
                isError = uiState.errorMessages.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            // --- Campo de Contraseña ---
            OutlinedTextField(
                value = uiState.password,
                onValueChange = viewModel::onPasswordChange,
                label = { Text("Contraseña") },
                isError = uiState.errorMessages.isNotEmpty(),
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))

            // 3. Botón de Ingreso ORIGINAL
            Button(
                onClick = viewModel::login,
                enabled = !uiState.isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Text("Ingresar")
                }
            }

            // ----------------------------------------------------
            // 🛑 BOTÓN TEMPORAL PARA NAVEGACIÓN DIRECTA (PRUEBA) 🚀
            // ----------------------------------------------------
            // Código comentado para ocultar el botón de prueba.
            /*
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { onLoginSuccess() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("IR A BIENVENIDA (PRUEBA DIRECTA)")
            }
            */
            // ----------------------------------------------------

            // Agregamos un pequeño espacio si el botón de prueba fue comentado, para mantener el diseño
            Spacer(modifier = Modifier.height(16.dp))

            Spacer(modifier = Modifier.height(8.dp))

            // 4. Mensajes de Error
            if (uiState.errorMessages.isNotEmpty()) {
                Text(
                    text = uiState.errorMessages.joinToString("\n"),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            // 5. Botones de Navegación Secundaria
            TextButton(onClick = onGoRegister) {
                Text("¿No tienes cuenta? Regístrate")
            }
            TextButton(onClick = onGoRecoverPassword) {
                Text("¿Olvidaste tu contraseña?")
            }
        }
    }
}