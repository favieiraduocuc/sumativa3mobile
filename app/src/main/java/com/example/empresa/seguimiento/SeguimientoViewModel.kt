package com.example.empresa.seguimiento

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.empresa.data.repository.IPedidoRepository
import com.example.empresa.model.Pedido
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SeguimientoUiState(
    val pedido: Pedido? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val busquedaVacia: Boolean = false
)

@HiltViewModel
class SeguimientoViewModel @Inject constructor(
    private val pedidoRepository: IPedidoRepository
) : ViewModel() {

    private val _codigoInput = MutableStateFlow("")
    val codigoInput: StateFlow<String> = _codigoInput.asStateFlow()

    private val _uiState = MutableStateFlow(SeguimientoUiState())
    val uiState: StateFlow<SeguimientoUiState> = _uiState.asStateFlow()

    fun updateCodigo(newCodigo: String) {
        _codigoInput.value = newCodigo
        _uiState.update { it.copy(pedido = null, busquedaVacia = false, error = null) }
    }

    fun buscarPedido() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, busquedaVacia = false, error = null) }
            try {
                val codigo = _codigoInput.value
                val pedido = pedidoRepository.obtenerSeguimiento(codigo) // Llama al repositorio

                _uiState.update {
                    it.copy(
                        pedido = pedido,
                        busquedaVacia = pedido == null,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }
}