package com.example.empresa.registro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.empresa.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
// Dentro de RegistroViewModel.kt, al inicio
import com.example.empresa.data.repository.IUserRepository
// Estado de la UI para la pantalla de Registro
data class RegistroUiState(
    val nombre: String = "",
    val email: String = "",
    val contrasena: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class RegistroViewModel @Inject constructor(
    private val userRepository: IUserRepository // Inyectado por Hilt
) : ViewModel() {

    var uiState by mutableStateOf(RegistroUiState())
        private set

    // Evento de navegación: se usará para ir a la pantalla de Login al tener éxito
    var onRegistrationSuccess: (() -> Unit)? = null

    // --- Funciones de actualización de estado ---
    fun updateNombre(newNombre: String) {
        uiState = uiState.copy(nombre = newNombre, errorMessage = null)
    }

    fun updateEmail(newEmail: String) {
        uiState = uiState.copy(email = newEmail, errorMessage = null)
    }

    fun updateContrasena(newPass: String) {
        uiState = uiState.copy(contrasena = newPass, errorMessage = null)
    }

    // --- Función de Lógica de Negocio ---
    fun registrarUsuario() {
        if (uiState.nombre.isBlank() || uiState.email.isBlank() || uiState.contrasena.isBlank()) {
            uiState = uiState.copy(errorMessage = "Todos los campos son obligatorios.")
            return
        }

        // Agregar más validaciones aquí (ej. formato de email)

        uiState = uiState.copy(isLoading = true, errorMessage = null)

        viewModelScope.launch {
            // Creamos el objeto Usuario con la contraseña ANTES del hash
            val nuevoUser = User(
                name = uiState.nombre,
                email = uiState.email,
                // Nota: La capa Repository aplica el HASH a esta contraseña
                passwordHash = uiState.contrasena
            )

            // Llamada al Repositorio usando la función suspend (Coroutines)
            val registroExitoso = userRepository.agregarUsuario(nuevoUser)

            uiState = uiState.copy(isLoading = false)

            if (registroExitoso) {
                // Éxito: Navegamos a la pantalla de Login
                onRegistrationSuccess?.invoke()
            } else {
                // Fallo: El error más común es que el email ya exista
                uiState = uiState.copy(errorMessage = "Error de registro. El email puede estar en uso.")
            }
        }
    }
}