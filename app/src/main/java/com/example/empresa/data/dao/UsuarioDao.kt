package com.example.empresa.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.empresa.model.User

@Dao
interface UsuarioDao {

    @Insert
    suspend fun insertarUsuario(user: User): Long

    @Query("SELECT * FROM usuario WHERE email = :email AND passwordHash = :passwordHash LIMIT 1")
    suspend fun buscarUsuario(email: String, passwordHash: String): User?

    @Query("SELECT COUNT(id) FROM usuario WHERE email = :email")
    suspend fun contarPorEmail(email: String): Int
}