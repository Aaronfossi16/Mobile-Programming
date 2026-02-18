package com.example.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.app.data.AuthService
import com.example.app.data.local.DataStoreManager

class AuthViewModelFactory(
    private val authService: AuthService,
    private val dataStoreManager: DataStoreManager
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            return AuthViewModel(authService, dataStoreManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}