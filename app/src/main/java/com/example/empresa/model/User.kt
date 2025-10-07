package com.example.empresa.model
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuario")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0, // Clave primaria para vincular los pedidos.
    val name: String,
    val email: String,
    val passwordHash: String // ALMACENA SIEMPRE EL HASH
)