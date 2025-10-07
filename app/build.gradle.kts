plugins {
    // Plugins que ya tenías
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

    // ⬇️ PLUGINS AÑADIDOS PARA KAPT (ROOM/HILT) Y HILT ⬇️
    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.example.empresa"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.empresa"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // Dependencias que ya tenías
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Dependencias de prueba
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Compose Navigation (Manteniendo tu versión 2.7.7)
    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("androidx.compose.material3:material3:1.2.1") // Ya lo tenías, mantenemos

    // =======================================================
    // ⬇️ NUEVAS DEPENDENCIAS REQUERIDAS PARA LA ARQUITECTURA ⬇️
    // =======================================================

    // 1. HILT / INYECCIÓN DE DEPENDENCIAS
    implementation("com.google.dagger:hilt-android:2.48")
    // Procesador de anotaciones para generar el código de inyección
    kapt("com.google.dagger:hilt-android-compiler:2.48")
    // Para inyectar ViewModels en Composable
    implementation("androidx.hilt:hilt-navigation-compose:1.1.0")

    // 2. ROOM / SQLITE
    val room_version = "2.6.1"
    implementation("androidx.room:room-runtime:$room_version")
    // Soporte para Coroutines (suspension functions y Flow)
    implementation("androidx.room:room-ktx:$room_version")
    // Procesador de anotaciones para generar las implementaciones de Room (DAO)
    kapt("androidx.room:room-compiler:$room_version")

    // 3. DATASTORE / GESTIÓN DE SESIÓN
    // Librería para guardar el ID de usuario de forma asíncrona
    implementation("androidx.datastore:datastore-preferences:1.0.0")
    implementation("androidx.compose.material3:material3:1.2.1") // O la última versión estable
    implementation("androidx.compose.material:material:1.6.8") // O la última versión estable

    // Core testing
    testImplementation("junit:junit:4.13.2")
// Mockito for mocking dependencies
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.2.1")
// Coroutines testing (Crucial for testing ViewModels with StateFlow/suspend functions)
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.0")
// Arch component testing utility (Optional, but often useful)
    testImplementation("androidx.arch.core:core-testing:2.2.0")
}
