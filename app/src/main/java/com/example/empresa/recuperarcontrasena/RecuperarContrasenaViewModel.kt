package com.example.empresa.ui.recuperarcontrasena

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope // ⬅️ IMPORTACIÓN NECESARIA PARA viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import com.example.empresa.data.repository.IUserRepository
import kotlinx.coroutines.launch // ⬅️ IMPORTACIÓN NECESARIA PARA launch

@HiltViewModel
class RecuperarContrasenaViewModel @Inject constructor(
    private val userRepository: IUserRepository
) : ViewModel() {

    var email by mutableStateOf("")
        private set
    var mensaje by mutableStateOf("")
        private set

    fun onEmailChange(newValue: String) {
        email = newValue
        mensaje = ""
    }

    fun enviarInstrucciones() {
        // 1. Manejar validación simple inmediatamente
        if (email.isBlank()) {
            mensaje = "Por favor, ingrese su email."
            return
        }

        // 2. ✅ CORRECCIÓN CLAVE: Lanzar una coroutine
        viewModelScope.launch {
            // Se puede agregar lógica de 'isLoading' aquí si lo necesitas

            val emailFound = userRepository.emailExiste(email)

            if (!emailFound) {
                mensaje = "Email no encontrado. Por favor, intente con otro."
            } else {
                // Aquí iría la lógica real para enviar el email de recuperación
                mensaje = "Instrucciones de recuperación enviadas a su correo."
            }
        }
    }
}