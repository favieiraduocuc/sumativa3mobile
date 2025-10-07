package com.example.empresa.presentation.listadopedidos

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

// 1. Definición del Estado de la UI
data class ListadoPedidosUiState(
    val pedidos: List<Pedido> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class ListadoPedidosViewModel @Inject constructor(
    private val sessionManager: UserSessionManager,
    private val pedidoRepository: IPedidoRepository
) : ViewModel() {

    // 2. Definición del StateFlow que expone el estado a la vista
    private val _uiState = MutableStateFlow(ListadoPedidosUiState())
    val uiState: StateFlow<ListadoPedidosUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {

            // 🚨 MODIFICACIÓN TEMPORAL DE DEPURACIÓN 🚨
            // Ignoramos el ID de la sesión y cargamos TODOS los pedidos.
            // Si la precarga funcionó, verás los 3 pedidos de prueba.
            pedidoRepository.obtenerTodosLosPedidosGlobal().collect { pedidos ->
                _uiState.update {
                    it.copy(
                        pedidos = pedidos,
                        isLoading = false
                    )
                }
            }
            // ---------------------------------------------
        }
    }
}