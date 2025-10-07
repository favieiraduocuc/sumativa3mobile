package com.example.empresa.model
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "pedidos",
    // Esta es la línea que requiere la importación de 'Index'
    indices = [Index(value = ["usuarioId"])],

    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["usuarioId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Pedido(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // ✅ CORRECCIÓN CLAVE: Agregamos un valor por defecto
    val usuarioId: Int = 0,

    val codigoSeguimiento: String,
    val descripcion: String,
    val estado: String
)