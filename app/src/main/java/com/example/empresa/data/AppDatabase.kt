package com.example.empresa.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.empresa.model.User
import com.example.empresa.model.Pedido // Importa sua nova entidade Pedido
import com.example.empresa.data.dao.UsuarioDao
import com.example.empresa.data.dao.PedidoDao

@Database(
    entities = [User::class, Pedido::class], // Lista todas as entidades
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun pedidoDao(): PedidoDao // Agrega o novo DAO
}