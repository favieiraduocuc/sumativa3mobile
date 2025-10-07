package com.example.empresa.navigation

import androidx.navigation.navArgument
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.empresa.pedidos.ListadoPedidosScreen
import com.example.empresa.login.LoginScreen
import com.example.empresa.login.LoginViewModel
import com.example.empresa.pedidos.ListadoPedidosViewModel

// ✅ IMPORTACIÓN DE LA NUEVA PANTALLA DE BIENVENIDA
import com.example.empresa.general.BienvenidaScreen

// ⚠️ Importaciones añadidas para la prueba de navegación mínima
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        // --- RUTA DE LOGIN ---
        composable(Routes.LOGIN) {
            val loginViewModel: LoginViewModel = hiltViewModel()

            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = {
                    // ✅ CAMBIO CLAVE: Navegación a la nueva pantalla simple
                    navController.navigate(Routes.BIENVENIDA) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onGoRegister = { navController.navigate(Routes.REGISTRO) },
                onGoRecoverPassword = { navController.navigate(Routes.RECUPERAR_CONTRASENA) }
            )
        }

        // --- ✅ NUEVA RUTA DE BIENVENIDA (DESTINO SIMPLE) ---
        composable(Routes.BIENVENIDA) {
            BienvenidaScreen(
                onContinue = {
                    // Después de 2s, navega al menú real
                    navController.navigate(Routes.PEDIDOS_LISTA) {
                        popUpTo(Routes.BIENVENIDA) { inclusive = true }
                    }
                }
            )
        }

        // --- RUTA DE REGISTRO (CON PRUEBA DE UI SIMPLE) ---
        composable(Routes.REGISTRO) {
            Scaffold(
                topBar = { CenterAlignedTopAppBar(title = { Text("Pantalla de Prueba - Registro") }) }
            ) { paddingValues ->
                Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                    Text("¡Navegación EXITOSA!")
                }
            }
        }

        // --- RUTA: DASHBOARD/MENÚ DE PEDIDOS (Ahora es el segundo destino) ---
        composable(Routes.PEDIDOS_LISTA) {
            ListadoPedidosScreen(
                onGoToList = {
                    navController.navigate(Routes.PEDIDOS_LISTA_REAL)
                },
                onGoToSearch = {
                    navController.navigate(Routes.BUSCAR_PEDIDO)
                }
            )
        }

        // -------------------------------------------------------------
        // --- RUTAS NUEVAS PARA EL FLUJO DE LOS BOTONES ---

        // 1. RUTA: LISTADO REAL (Aquí sí inyectamos el ViewModel)
        composable(Routes.PEDIDOS_LISTA_REAL) {
            // ListadoPedidosRealScreen(viewModel = hiltViewModel())
        }

        // 2. RUTA: BÚSQUEDA POR CÓDIGO
        composable(Routes.BUSCAR_PEDIDO) {
            // SeguimientoScreen(...)
        }

        // -------------------------------------------------------------

        // --- RUTA DE SEGUIMIENTO CON ARGUMENTO ---
        composable(
            route = "${Routes.SEGUIMIENTO_PEDIDO}/{codigo}",
            arguments = listOf(navArgument("codigo") { type = NavType.StringType })
        ) { backStackEntry ->
            val codigo = backStackEntry.arguments?.getString("codigo") ?: return@composable
            // SeguimientoPedidoScreen(codigo = codigo)
        }
    }
}