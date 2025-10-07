package com.example.empresa.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

// Nombre del archivo DataStore
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

@Singleton
class UserSessionManager @Inject constructor(@ApplicationContext context: Context) {

    private val dataStore = context.dataStore

    private object PreferencesKeys {
        val USER_ID = intPreferencesKey("user_id")
    }

    /**
     * FUNCIÓN CORREGIDA: Cambiamos 'guardarUsuarioId' a 'saveUserId' para resolver el error del ViewModel.
     */
    suspend fun saveUserId(userId: Int) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.USER_ID] = userId
        }
    }

    // La fuente de verdad que usaremos en el ViewModel
    val usuarioIdFlow: Flow<Int> = dataStore.data
        .map { preferences ->
            // Devuelve 0 si no hay usuario logueado.
            preferences[PreferencesKeys.USER_ID] ?: 0
        }

    suspend fun limpiarSesion() {
        dataStore.edit { preferences ->
            preferences.remove(PreferencesKeys.USER_ID)
        }
    }
}