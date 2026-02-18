package com.example.app.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.data.AuthResult
import com.example.app.data.AuthService
import com.example.app.data.local.DataStoreManager
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authService: AuthService,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _authState = MutableLiveData<AuthResult?>()
    val authState: LiveData<AuthResult?> = _authState

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _authState.value = AuthResult.Loading

            val result = authService.login(email, password)
            _authState.value = result
            _isLoading.value = false

            if (result is AuthResult.Success) {
                dataStoreManager.saveLoginState(
                    result.user.email,
                    result.user.name,
                    result.token
                )
            }
        }
    }

    fun signup(name: String, email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _authState.value = AuthResult.Loading

            val result = authService.signup(name, email, password)
            _authState.value = result
            _isLoading.value = false

            if (result is AuthResult.Success) {
                dataStoreManager.saveLoginState(
                    result.user.email,
                    result.user.name,
                    result.token
                )
            }
        }
    }

    fun clearAuthState() {
        _authState.value = null
    }
}