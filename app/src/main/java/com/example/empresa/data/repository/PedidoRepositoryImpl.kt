package com.example.empresa.data.repository

import com.example.empresa.data.repository.IPedidoRepository
import com.example.empresa.model.Pedido
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

// Simulación de datos: CORREGIDO para usar 'usuarioId'
private val SIMULATED_PEDIDOS = listOf(
    Pedido(id = 1, usuarioId = 101, estado = "PENDIENTE", descripcion = "Paquete A", codigoSeguimiento = "COD123"),
    Pedido(id = 2, usuarioId = 101, estado = "EN_TRANSITO", descripcion = "Documentos B", codigoSeguimiento = "COD456"),
    Pedido(id = 3, usuarioId = 102, estado = "ENTREGADO", descripcion = "Equipo C", codigoSeguimiento = "COD789")
)

@Singleton
class PedidoRepositoryImpl @Inject constructor(
    // Aquí van tus dependencias reales.
) : IPedidoRepository {

    /**
     * Devuelve un Flow con la lista de pedidos simulados para un usuario específico.
     */
    override fun obtenerPedidos(userId: Int): Flow<List<Pedido>> = flow {
        delay(300)
        // Filtramos los pedidos simulados por el ID del usuario
        val pedidosUsuario = SIMULATED_PEDIDOS.filter { it.usuarioId == userId }
        emit(pedidosUsuario)
    }

    // ✅ FUNCIÓN AGREGADA para resolver el error de implementación
    /**
     * Devuelve TODOS los pedidos simulados (usado para depuración).
     */
    override fun obtenerTodosLosPedidosGlobal(): Flow<List<Pedido>> = flow {
        delay(300)
        emit(SIMULATED_PEDIDOS)
    }

    /**
     * Busca un pedido simulado por su código de seguimiento.
     */
    override suspend fun obtenerSeguimiento(codigo: String): Pedido? {
        delay(200)
        return SIMULATED_PEDIDOS.find { it.codigoSeguimiento == codigo }
    }

    /**
     * Simulación de precarga (no realiza ninguna acción real).
     */
    override suspend fun precargarPedidos(userId: Int) {
        println("Simulando precarga de pedidos para el usuario: $userId")
        delay(50)
    }
}