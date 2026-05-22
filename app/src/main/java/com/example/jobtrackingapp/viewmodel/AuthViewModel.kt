package com.example.jobtrackingapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jobtrackingapp.data.local.entity.User
import com.example.jobtrackingapp.data.repository.AppRepository
import com.example.jobtrackingapp.util.PasswordHasher
import com.example.jobtrackingapp.util.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: AppRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    val isLoggedIn = sessionManager.isLoggedIn
    val userRole = sessionManager.userRole

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val user = repository.getUserByEmail(email)
            if (user != null && PasswordHasher.verifyPassword(password, user.passwordHash)) {
                sessionManager.saveSession(user.id, user.role, user.name)
                _authState.value = AuthState.Success(user)
            } else {
                _authState.value = AuthState.Error("Invalid email or password")
            }
        }
    }

    fun signUp(name: String, email: String, password: String, role: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val existingUser = repository.getUserByEmail(email)
            if (existingUser != null) {
                _authState.value = AuthState.Error("User already exists")
            } else {
                val newUser = User(
                    email = email,
                    passwordHash = PasswordHasher.hashPassword(password),
                    name = name,
                    role = role
                )
                val id = repository.insertUser(newUser)
                sessionManager.saveSession(id, role, name)
                _authState.value = AuthState.Success(newUser.copy(id = id))
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            sessionManager.clearSession()
            _authState.value = AuthState.Idle
        }
    }

    fun resetState() {
        _authState.value = AuthState.Idle
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val user: User) : AuthState()
    data class Error(val message: String) : AuthState()
}
