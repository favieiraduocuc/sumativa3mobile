package com.example.empresa.pedidos // Tu paquete actual según la imagen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.empresa.data.UserSessionManager
import com.example.empresa.data.repository.IPedidoRepository
import com.example.empresa.model.Pedido
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

// 1. Definición del Estado de la UI (Debe ir en ListadoPedidosUiState.kt si usas archivos separados,
// o puedes ponerlo aquí temporalmente si es más fácil)

data class ListadoPedidosUiState(
    val pedidos: List<Pedido> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

// Asegúrate de que tu ListadoPedidosViewModel está en este archivo
@HiltViewModel
class ListadoPedidosViewModel @Inject constructor(
    private val sessionManager: UserSessionManager,
    private val pedidoRepository: IPedidoRepository
) : ViewModel() {

    // 2. Definición del StateFlow
    private val _uiState = MutableStateFlow(ListadoPedidosUiState())
    val uiState: StateFlow<ListadoPedidosUiState> = _uiState.asStateFlow()

    init {
        // 3. Lógica de carga
        viewModelScope.launch {

            // 🚨 USANDO FUNCIÓN GLOBAL TEMPORAL 🚨
            pedidoRepository.obtenerTodosLosPedidosGlobal().collect { pedidos ->
                _uiState.update {
                    it.copy(
                        pedidos = pedidos,
                        isLoading = false
                    )
                }
            }
            // Recuerda: Si funciona, debes cambiar esto a la lógica de sesión (obtenerPedidos(userId)).
        }
    }
}