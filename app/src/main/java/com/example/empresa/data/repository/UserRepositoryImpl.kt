package com.example.empresa.data.repository

import com.example.empresa.data.dao.UsuarioDao
import com.example.empresa.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

// Función de Hashing: Usamos una implementación simple, pero es clave para la seguridad.
private fun hashPassword(password: String): String {
    // Nota: Esto es un hash simple. En producción, usa BCrypt o Scrypt.
    return password.hashCode().toString()
}

/**
 * Implementación concreta del repositorio de usuarios.
 * Gestiona la interacción con la fuente de datos (UsuarioDao).
 */
class UserRepositoryImpl @Inject constructor(
    private val usuarioDao: UsuarioDao
) : IUserRepository {

    /**
     * ✅ FUNCIÓN FALTANTE: Agrega un nuevo usuario, realizando hash de la contraseña.
     */
    override suspend fun agregarUsuario(user: User): Boolean = withContext(Dispatchers.IO) {
        // 1. Lógica de validación: El email no puede existir
        if (usuarioDao.contarPorEmail(user.email) > 0) {
            return@withContext false
        }

        // 2. Seguridad: Hashing de la contraseña antes de guardar
        // Se asume que el campo para guardar el hash se llama 'passwordHash' en el modelo User
        val usuarioConHash = user.copy(passwordHash = hashPassword(user.passwordHash))

        // 3. Insertar y manejar posibles errores de DB
        return@withContext try {
            usuarioDao.insertarUsuario(usuarioConHash)
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * ✅ FUNCIÓN FALTANTE: Verifica si un email ya está en la base de datos.
     */
    override suspend fun emailExiste(email: String): Boolean = withContext(Dispatchers.IO) {
        return@withContext usuarioDao.contarPorEmail(email) > 0
    }

    /**
     * Implementación de la función de autenticación (requerida por LoginViewModel).
     */
    override suspend fun authenticateUser(username: String, password: String): User? = withContext(Dispatchers.IO) {
        // 1. Aplicar hash a la contraseña ingresada
        val passwordHash = hashPassword(password)

        // 2. Buscar al usuario en la base de datos (asumiendo que username es el email)
        return@withContext usuarioDao.buscarUsuario(username, passwordHash)
    }
}