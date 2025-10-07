package com.example.empresa.data.repository

import com.example.empresa.data.dao.PedidoDao
import com.example.empresa.data.repository.IPedidoRepository
import com.example.empresa.model.Pedido
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

// Clase de implementación concreta que vive en 'data.repository'
class PedidoRepository(private val pedidoDao: PedidoDao) : IPedidoRepository {

    // Función clave que retorna Flow<List<Pedido>> (Colección Reactiva)
    override fun obtenerPedidos(userId: Int): Flow<List<Pedido>> {
        return pedidoDao.getPedidosByUsuario(userId)
    }

    // Función para la pantalla de seguimiento (uso de 'suspend')
    override suspend fun obtenerSeguimiento(codigo: String): Pedido? = withContext(Dispatchers.IO) {
        return@withContext pedidoDao.getPedidoByCodigo(codigo)
    }

    // Función para precargar datos la primera vez que un usuario se loguea
    override suspend fun precargarPedidos(userId: Int) = withContext(Dispatchers.IO) {
        // Usamos .first() en el Flow para verificar rápidamente si ya hay pedidos.
        val pedidosActuales = obtenerPedidos(userId).first()

        if (pedidosActuales.isEmpty()) {
            val pedidosDePrueba = listOf(
                Pedido(usuarioId = userId, codigoSeguimiento = "ENV-45678", descripcion = "Paquete grande", estado = "En Distribución"),
                Pedido(usuarioId = userId, codigoSeguimiento = "ENV-90123", descripcion = "Documentos urgentes", estado = "Entregado"),
                Pedido(usuarioId = userId, codigoSeguimiento = "ENV-00001", descripcion = "Regalo", estado = "En Tránsito")
            )
            pedidosDePrueba.forEach { pedidoDao.insertarPedido(it) }
        }
    }

    // ✅ IMPLEMENTACIÓN AGREGADA para resolver el error de compilación
    override fun obtenerTodosLosPedidosGlobal(): Flow<List<Pedido>> {
        return pedidoDao.getAllPedidos()
    }
}