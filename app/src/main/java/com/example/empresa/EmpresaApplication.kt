package com.example.empresa

import android.app.Application
import dagger.hilt.android.HiltAndroidApp // Importación necesaria

@HiltAndroidApp
class EmpresaApplication : Application() {
    // La clase puede estar vacía; la anotación se encarga de todo.
}