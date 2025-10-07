package com.example.empresa.di

import com.example.empresa.data.repository.IPedidoRepository
import com.example.empresa.data.repository.PedidoRepositoryImpl
import com.example.empresa.data.repository.IUserRepository
import com.example.empresa.data.repository.UserRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Módulo de Hilt para enlazar interfaces de Repositorios con sus implementaciones concretas.
 * Usa @Binds para las interfaces que tienen una única implementación.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    // --- Repositorio de Pedidos ---
    // Enlaza la interfaz IPedidoRepository a su implementación concreta (PedidoRepositoryImpl).
    @Binds
    @Singleton
    abstract fun bindPedidoRepository(
        pedidoRepositoryImpl: PedidoRepositoryImpl
    ): IPedidoRepository

    // --- Repositorio de Usuario (Incluido si lo necesitas) ---
    // Enlaza la interfaz IUserRepository a su implementación concreta (UserRepositoryImpl).
    @Binds
    @Singleton
    abstract fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): IUserRepository
}
