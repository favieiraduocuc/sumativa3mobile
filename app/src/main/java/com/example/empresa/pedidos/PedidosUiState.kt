// Contenido probable de PedidosUiState.kt
package com.example.empresa.pedidos

import com.example.empresa.model.Pedido

data class PedidosUiState(
    val pedidos: List<Pedido> = emptyList(),
    val isLoading: Boolean = true,
    val userId: Int = 0
)