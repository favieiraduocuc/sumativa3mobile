package com.example.empresa.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.empresa.model.Pedido
import kotlinx.coroutines.flow.Flow

@Dao
interface PedidoDao {

    @Insert
    suspend fun insertarPedido(pedido: Pedido)

    // Función principal (la que filtra por ID, la mantenemos)
    @Query("SELECT * FROM pedidos WHERE usuarioId = :userId ORDER BY id DESC")
    fun getPedidosByUsuario(userId: Int): Flow<List<Pedido>>

    // Para la pantalla de seguimiento (la mantenemos)
    @Query("SELECT * FROM pedidos WHERE codigoSeguimiento = :codigo LIMIT 1")
    suspend fun getPedidoByCodigo(codigo: String): Pedido?

    // ✅ FUNCIÓN AGREGADA: Obtiene todos los pedidos, ignorando el ID.
    @Query("SELECT * FROM pedidos ORDER BY id DESC")
    fun getAllPedidos(): Flow<List<Pedido>>
}