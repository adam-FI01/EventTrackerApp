package com.example.adamfineeventtrackerapp.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.adamfineeventtrackerapp.data.AuthRepository
import com.example.adamfineeventtrackerapp.data.AuthRepository.RegisterResult
import com.example.adamfineeventtrackerapp.data.MigrationFailedException
import kotlinx.coroutines.launch

// Login logic
class LoginViewModel(private val authRepository: AuthRepository) : ViewModel() {

    var username by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set

    // Message to show the user
    var message by mutableStateOf<String?>(null)
        private set

    fun onUsernameChange(value: String) { username = value }
    fun onPasswordChange(value: String) { password = value }

    fun login(onSuccess: (username: String) -> Unit) {
        viewModelScope.launch {
            try {
                if (authRepository.login(username, password)) {
                    onSuccess(username)
                } else {
                    message = "Invalid username or password!"
                }
            } catch (_: MigrationFailedException) {
                message = UPGRADE_FAILED
            }
        }
    }

    fun register() {
        viewModelScope.launch {
            message = try {
                when (authRepository.register(username, password)) {
                    RegisterResult.SUCCESS -> "Account Created! You can now log in."
                    RegisterResult.MISSING_FIELDS -> "Fill in both fields to register!"
                    RegisterResult.USER_EXISTS -> "Username already exists!"
                    RegisterResult.FAILED -> "Could not create account. Please try again."
                }
            } catch (_: MigrationFailedException) {
                UPGRADE_FAILED
            }
        }
    }

    fun onMessageShown() { message = null }

    companion object {
        // Shown if the database upgrade fails
        private const val UPGRADE_FAILED = "Could not upgrade your saved data. Nothing was lost. Please reopen the app."

        fun factory(authRepository: AuthRepository): ViewModelProvider.Factory = viewModelFactory {
            initializer { LoginViewModel(authRepository) }
        }
    }
}
