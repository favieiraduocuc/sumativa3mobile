package com.example.empresa.di

import android.content.Context
import androidx.room.Room
import com.example.empresa.data.AppDatabase
import com.example.empresa.data.dao.UsuarioDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Módulo de Hilt para proporcionar instancias de la base de datos Room y sus DAOs.
 * Se instala en SingletonComponent para que las instancias vivan durante toda la app.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DATABASE_NAME = "empresa_database"

    /**
     * Provee la instancia Singleton de AppDatabase.
     * Hilt inyecta el Context de la aplicación automáticamente.
     */
    @Singleton
    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            DATABASE_NAME
        )
            // Permite la reconstrucción de la base de datos si cambian las entidades (solo para desarrollo).
            .fallbackToDestructiveMigration()
            .build()
    }

    /**
     * Provee la instancia Singleton de UsuarioDao.
     * Hilt inyecta AppDatabase, obtenida del método 'provideAppDatabase'.
     */
    @Singleton
    @Provides
    fun provideUsuarioDao(appDatabase: AppDatabase): UsuarioDao {
        return appDatabase.usuarioDao()
    }

    // Agrega aquí más métodos @Provides si necesitas inyectar otros DAOs (e.g., PedidosDao).
}
