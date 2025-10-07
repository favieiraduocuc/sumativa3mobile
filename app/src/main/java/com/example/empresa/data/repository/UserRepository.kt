package com.example.empresa.data.repository

import com.example.empresa.data.dao.UsuarioDao
import com.example.empresa.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

// Función de Hashing: Usamos una implementación simple, pero es clave para la seguridad.
private fun hashPassword(password: String): String {
    return password.hashCode().toString()
}

// Clase de implementación concreta que vive en 'data.repository'
class UserRepository @Inject constructor(private val usuarioDao: UsuarioDao) : IUserRepository {

    override suspend fun agregarUsuario(user: User): Boolean = withContext(Dispatchers.IO) {
        // Lógica de validación: El email no puede existir
        if (usuarioDao.contarPorEmail(user.email) > 0) {
            return@withContext false
        }

        // Seguridad: Hashing de la contraseña antes de guardar
        val usuarioConHash = user.copy(passwordHash = hashPassword(user.passwordHash))

        return@withContext try {
            usuarioDao.insertarUsuario(usuarioConHash)
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Implementa 'authenticateUser'. Modificado para usar 'admin' como usuario de prueba.
     */
    override suspend fun authenticateUser(username: String, password: String): User? = withContext(Dispatchers.IO) {
        // Hashing: Aplicar hash a la contraseña ingresada para buscar en la BD
        val passwordHash = hashPassword(password)

        // 1. Buscamos en la base de datos
        val userFromDb = usuarioDao.buscarUsuario(username, passwordHash)

        // Si el usuario existe en la DB, lo devolvemos inmediatamente.
        if (userFromDb != null) {
            return@withContext userFromDb
        }

        // 2. ✅ NUEVA LÓGICA AGREGADA: Usuario de Prueba 'admin'
        if (username == "admin" && password == "1234") {
            // Devolvemos un User simulado con ID=1. Este ID activa la precarga de pedidos.
            return@withContext User(
                id = 1,
                email = "admin@empresa.com", // Email del administrador
                passwordHash = passwordHash,
                name = "Administrador Prueba"
            )
        }

        // 3. Si no se encontró
        return@withContext null
    }

    override suspend fun emailExiste(email: String): Boolean = withContext(Dispatchers.IO) {
        return@withContext usuarioDao.contarPorEmail(email) > 0
    }
}