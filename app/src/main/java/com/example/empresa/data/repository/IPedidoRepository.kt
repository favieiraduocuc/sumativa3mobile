package com.example.empresa.data.repository

import kotlinx.coroutines.flow.Flow
import com.example.empresa.model.Pedido

interface IPedidoRepository {
    fun obtenerPedidos(userId: Int): Flow<List<Pedido>>
    suspend fun obtenerSeguimiento(codigo: String): Pedido?
    suspend fun precargarPedidos(userId: Int)

    // ✅ FUNCIÓN AGREGADA
    fun obtenerTodosLosPedidosGlobal(): Flow<List<Pedido>>
}