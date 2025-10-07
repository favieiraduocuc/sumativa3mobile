package com.example.empresa.data.repository

import com.example.empresa.model.User

/**
 * Interfaz que define las operaciones del repositorio de Usuarios.
 * Es el contrato que la implementación de UserRepository debe seguir.
 */
interface IUserRepository {

    /**
     * Intenta registrar un nuevo usuario en la base de datos.
     * @param user El objeto Usuario a registrar, conteniendo la contraseña plana temporalmente.
     * @return true si el registro fue exitoso, false si el email ya existe o hubo un error.
     */
    suspend fun agregarUsuario(user: User): Boolean

    /**
     * Verifica si un email ya está registrado en la base de datos.
     */
    suspend fun emailExiste(email: String): Boolean

    /**
     * Intenta autenticar a un usuario con un nombre de usuario y una contraseña.
     * Este método reemplaza a 'buscarUsuario' para evitar redundancia.
     *
     * @return El objeto [User] si la autenticación es exitosa, o [null] si falla.
     */
    suspend fun authenticateUser(username: String, password: String): User?
}