package com.example.empresa.pedidos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.empresa.data.repository.IPedidoRepository
import com.example.empresa.data.UserSessionManager
import com.example.empresa.model.Pedido
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PedidosViewModel @Inject constructor(
    private val pedidoRepository: IPedidoRepository,
    private val sessionManager: UserSessionManager
) : ViewModel() {

    // El StateFlow es completamente reactivo al ID de usuario en la sesión.
    val uiState: StateFlow<PedidosUiState> = sessionManager.usuarioIdFlow
        .flatMapLatest { userId ->
            if (userId == 0) {
                // Caso 1: Usuario no logueado (ID = 0).
                flowOf(PedidosUiState(pedidos = emptyList(), isLoading = false, userId = 0))
            } else {
                // Caso 2: Usuario logueado (ID > 0).
                pedidoRepository.obtenerPedidos(userId) // Función corregida
                    .map { pedidosList ->
                        PedidosUiState(
                            pedidos = pedidosList,
                            isLoading = false,
                            userId = userId
                        )
                    }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = PedidosUiState()
        )
}