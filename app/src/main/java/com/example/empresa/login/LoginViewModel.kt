package com.example.empresa.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.empresa.data.repository.IUserRepository
import com.example.empresa.data.UserSessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel que maneja la lógica de negocio y el estado de la pantalla de Login.
 *
 * @param userRepository Repositorio de usuarios para autenticación y acceso a datos.
 * @param sessionManager Manejador de sesión para guardar el ID de usuario autenticado.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(
    private val userRepository: IUserRepository,
    private val sessionManager: UserSessionManager
) : ViewModel() {

    // Estado privado y mutable que solo el ViewModel puede modificar.
    private val _uiState = MutableStateFlow(LoginUiState())
    // Estado público e inmutable que la UI consume (LoginScreen).
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    /** Actualiza el valor del campo de usuario. */
    fun onUsernameChange(newUsername: String) {
        _uiState.update { it.copy(username = newUsername, errorMessages = emptyList()) }
    }

    /** Actualiza el valor del campo de contraseña. */
    fun onPasswordChange(newPassword: String) {
        _uiState.update { it.copy(password = newPassword, errorMessages = emptyList()) }
    }

    /** Inicia el proceso de login. */
    fun login() {
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            try {
                // 1. Lógica de Autenticación
                val user = userRepository.authenticateUser(
                    _uiState.value.username,
                    _uiState.value.password
                )

                if (user != null) {
                    // 2. Éxito: Guardar sesión y actualizar UI
                    sessionManager.saveUserId(user.id)
                    _uiState.update {
                        it.copy(
                            isLoggedIn = true,
                            loggedInUserId = user.id,
                            isLoading = false,
                            errorMessages = emptyList()
                        )
                    }
                } else {
                    // 3. Fallo: Mostrar error
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessages = listOf("Usuario o contraseña incorrectos.")
                        )
                    }
                }
            } catch (e: Exception) {
                // 4. Manejo de excepciones (ej. problemas de red/DB)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessages = listOf("Error de conexión. Inténtalo de nuevo.")
                    )
                }
            }
        }
    }
}
