package com.example.empresa.registro

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.empresa.data.repository.IUserRepository
import com.example.empresa.model.User // Asegúrate de importar tu clase User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

// ----------------------------------------------------------------
// NOTA: Se asume que tu clase User se ve así para la prueba
// data class User(val name: String, val email: String, val passwordHash: String)
// ----------------------------------------------------------------

@ExperimentalCoroutinesApi
class RegistroViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    // Mock del repositorio (la única dependencia del ViewModel)
    private val mockUserRepository = mock<IUserRepository>()

    private lateinit var viewModel: RegistroViewModel

    @Before
    fun setup() {
        // Establece el TestDispatcher para controlar las corrutinas
        Dispatchers.setMain(testDispatcher)

        // Inicializa el ViewModel con el mock
        viewModel = RegistroViewModel(userRepository = mockUserRepository)
    }

    @After
    fun tearDown() {
        // Restaura el Dispatcher principal
        Dispatchers.resetMain()
    }

    // --- PRUEBAS DE ACTUALIZACIÓN DE ESTADO ---

    @Test
    fun updateNombre_changesUiStateName() {
        viewModel.updateNombre("Alex")
        assertEquals("Alex", viewModel.uiState.nombre)
        assertNull(viewModel.uiState.errorMessage) // Verifica que se borra el error anterior
    }

    @Test
    fun updateEmail_changesUiStateEmail() {
        viewModel.updateEmail("test@example.com")
        assertEquals("test@example.com", viewModel.uiState.email)
    }

    // --- PRUEBAS DE VALIDACIÓN LOCAL ---

    @Test
    fun registrarUsuario_emptyFields_showsValidationError() = runTest {
        // GIVEN: Solo se llena el nombre, dejando email y contraseña vacíos
        viewModel.updateNombre("Test")

        // WHEN
        viewModel.registrarUsuario()

        // THEN: Debe mostrar un error de validación local
        assertFalse("isLoading debe ser false en caso de validación fallida", viewModel.uiState.isLoading)
        assertNotNull("Debe existir un mensaje de error", viewModel.uiState.errorMessage)
        assertEquals("Todos los campos son obligatorios.", viewModel.uiState.errorMessage)
    }

    // --- PRUEBAS DE LÓGICA DE REGISTRO (MOCKING) ---

    @Test
    fun registrarUsuario_success_invokesOnRegistrationSuccess() = runTest {
        // GIVEN: Un callback mock para verificar la navegación y datos válidos
        var successCalled = false
        viewModel.onRegistrationSuccess = { successCalled = true }

        viewModel.updateNombre("SuccessUser")
        viewModel.updateEmail("success@test.com")
        viewModel.updateContrasena("secure123")

        // Configurar Mockito para devolver éxito (true)
        // Usamos 'any()' para que el mock acepte cualquier objeto User
        doReturn(true)
            .whenever(mockUserRepository)
            .agregarUsuario(any())

        // WHEN
        viewModel.registrarUsuario()
        runCurrent() // Ejecuta la corrutina

        // THEN
        assertFalse("isLoading debe ser false al finalizar", viewModel.uiState.isLoading)
        assertTrue("onRegistrationSuccess debe haber sido llamado", successCalled)
        assertNull("No debe haber errores", viewModel.uiState.errorMessage)

        // Verificamos que se llamó al repositorio exactamente con la información provista
        verify(mockUserRepository).agregarUsuario(
            User(
                name = "SuccessUser",
                email = "success@test.com",
                passwordHash = "secure123" // Se pasa la contraseña sin hash
            )
        )
    }

    @Test
    fun registrarUsuario_failure_showsRepositoryError() = runTest {
        // GIVEN: Datos válidos y un callback
        var successCalled = false
        viewModel.onRegistrationSuccess = { successCalled = true }

        viewModel.updateNombre("FailUser")
        viewModel.updateEmail("fail@test.com")
        viewModel.updateContrasena("123456")

        // Configurar Mockito para devolver fallo (false)
        doReturn(false)
            .whenever(mockUserRepository)
            .agregarUsuario(any())

        // WHEN
        viewModel.registrarUsuario()
        runCurrent()

        // THEN
        assertFalse("isLoading debe ser false al finalizar", viewModel.uiState.isLoading)
        assertFalse("onRegistrationSuccess NO debe haber sido llamado", successCalled)
        assertNotNull("Debe mostrar el error del repositorio", viewModel.uiState.errorMessage)
        assertEquals("Error de registro. El email puede estar en uso.", viewModel.uiState.errorMessage)
    }
}