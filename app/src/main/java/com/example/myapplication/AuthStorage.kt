package com.example.app.data

import kotlinx.coroutines.delay

data class User(
    val id: String,
    val email: String,
    val name: String,
    val avatarUrl: String? = null
)

sealed class AuthResult {
    data class Success(val user: User, val token: String) : AuthResult()
    data class Error(val message: String) : AuthResult()
    object Loading : AuthResult()
}

class AuthService {

    suspend fun login(email: String, password: String): AuthResult {
        delay(1500)

        return if (email.contains("@") && password.length >= 6) {
            AuthResult.Success(
                User(
                    id = "1",
                    email = email,
                    name = email.substringBefore("@")
                ),
                "token_${System.currentTimeMillis()}"
            )
        } else {
            AuthResult.Error("Invalid credentials")
        }
    }

    suspend fun signup(name: String, email: String, password: String): AuthResult {
        delay(1500)

        return if (name.isNotBlank() && email.contains("@") && password.length >= 6) {
            AuthResult.Success(
                User(
                    id = "1",
                    email = email,
                    name = name
                ),
                "token_${System.currentTimeMillis()}"
            )
        } else {
            AuthResult.Error("Please check your information")
        }
    }
}