package com.example.empresa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// ⭐️ Importaciones de las pantallas
import com.example.empresa.login.LoginScreen
import com.example.empresa.login.LoginViewModel
import com.example.empresa.general.BienvenidaScreen // ⬅️ ¡ESTA ES LA IMPORTACIÓN QUE FALTABA!
import com.example.empresa.registro.RegistroScreen
import com.example.empresa.registro.RegistroViewModel
import com.example.empresa.ui.recuperarcontrasena.RecuperarContrasenaScreen
import com.example.empresa.ui.theme.EmpresaTheme

// ⚠️ Importación de Hilt para la Actividad
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EmpresaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.LOGIN) {

        composable(Routes.LOGIN) {
            val loginViewModel = hiltViewModel<LoginViewModel>()

            LoginScreen(
                viewModel = loginViewModel,
                // ⚠️ TEMPORAL: Navega a la BienvenidaScreen después del login exitoso.
                onLoginSuccess = {
                    navController.navigate(Routes.BIENVENIDA)
                },
                onGoRegister = {
                    navController.navigate(Routes.REGISTRO)
                },
                onGoRecoverPassword = {
                    navController.navigate(Routes.RECUPERAR_CONTRASENA)
                }
            )
        }

        composable(Routes.REGISTRO) {
            val registroViewModel = hiltViewModel<RegistroViewModel>()

            RegistroScreen(
                viewModel = registroViewModel,
                onRegistrationSuccess = {
                    navController.popBackStack()
                },
                onGoLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.RECUPERAR_CONTRASENA) {
            RecuperarContrasenaScreen(
                onGoBack = { navController.popBackStack() }
            )
        }

        // ⭐️ NUEVA RUTA: Agregamos la ruta de Bienvenida
        composable(Routes.BIENVENIDA) {
            BienvenidaScreen(
                onContinue = {
                    // Después de la Bienvenida, vamos a la lista de pedidos (o a la pantalla principal real)
                    navController.navigate(Routes.PEDIDOS_LISTA) {
                        // Opcional: Esto asegura que el usuario no pueda volver a la Bienvenida o Login
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.PEDIDOS_LISTA) {
            Text("Estás en la Lista de Pedidos (Destino Final)")
            // Aquí iría tu composable de la lista de pedidos
        }
    }
}