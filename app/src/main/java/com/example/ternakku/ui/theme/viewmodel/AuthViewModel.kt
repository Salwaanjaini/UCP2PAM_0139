
package com.example.ternakku.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val message: String = "",
    val isSuccess: Boolean = false,
    val isLoggedIn: Boolean = false,
    val username: String = ""
)

class AuthViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = AuthRepository(
        application.applicationContext
    )

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    init {
        val savedToken = repository.getToken()

        if (!savedToken.isNullOrBlank()) {
            _uiState.value = AuthUiState(
                isLoggedIn = true
            )
        }
    }

    // LOGIN
    fun login(
        email: String,
        password: String
    ) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState(
                message = "Email dan password wajib diisi"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            repository.login(email.trim(), password)
                .onSuccess { response ->
                    _uiState.value = AuthUiState(
                        isSuccess = true,
                        isLoggedIn = true,
                        message = response.message,
                        username = response.user?.username ?: ""
                    )
                }
                .onFailure { error ->
                    _uiState.value = AuthUiState(
                        message = error.message ?: "Login gagal"
                    )
                }
        }
    }

    // REGISTER
    fun register(
        username: String,
        email: String,
        password: String
    ) {
        when {
            username.isBlank() ->
                showError("Username wajib diisi")

            username.trim().length < 3 ->
                showError("Username minimal 3 karakter")

            username.any { it.isWhitespace() } ->
                showError("Username tidak boleh mengandung spasi")

            email.isBlank() ->
                showError("Email wajib diisi")

            !android.util.Patterns.EMAIL_ADDRESS
                .matcher(email.trim()).matches() ->
                showError("Format email tidak valid")

            password.length < 8 ->
                showError("Password minimal 8 karakter")

            else -> {
                viewModelScope.launch {
                    _uiState.value = AuthUiState(isLoading = true)

                    repository.register(
                        username.trim(),
                        email.trim(),
                        password
                    )
                        .onSuccess { response ->
                            _uiState.value = AuthUiState(
                                isSuccess = true,
                                message = response.message
                            )
                        }
                        .onFailure { error ->
                            _uiState.value = AuthUiState(
                                message = error.message
                                    ?: "Registrasi gagal"
                            )
                        }
                }
            }
        }
    }

    // RESET STATE
    fun resetState() {
        _uiState.value = AuthUiState()
    }

    // LOGOUT
    fun logout() {
        repository.logout()
        _uiState.value = AuthUiState()
    }

    // ERROR HANDLING
    private fun showError(message: String) {
        _uiState.value = AuthUiState(
            message = message
        )
    }
}
