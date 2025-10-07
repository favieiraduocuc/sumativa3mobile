package com.example.empresa.login

/**
 * Define el estado actual de la interfaz de usuario de la pantalla de Login.
 * Los datos inmutables facilitan el manejo de estado en Compose.
 */
data class LoginUiState(
    // Campos del formulario
    val username: String = "",
    val password: String = "",

    // Estado de la operación
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val loggedInUserId: Int = -1, // ID del usuario al iniciar sesión con éxito

    // Manejo de errores
    val errorMessages: List<String> = emptyList()
)

