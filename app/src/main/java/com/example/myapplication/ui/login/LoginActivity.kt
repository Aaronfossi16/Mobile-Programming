package com.example.myapplication.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.myapplication.R
import com.example.myapplication.data.AuthResult
import com.example.myapplication.data.AuthService
import com.example.myapplication.data.local.DataStorageManager
import com.example.myapplication.databinding.ActivityLoginBinding
import com.example.myapplication.ui.main.MainActivity
import com.google.android.material.snackbar.Snackbar

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupAnimations()
        setupListeners()
    }

    private fun setupAnimations() {
        binding.logoImage.startAnimation(
            AnimationUtils.loadAnimation(this, R.anim.fade_in)
        )
    }

    private fun setupListeners() {
        binding.loginButton.setOnClickListener {
            val email = binding.emailEdit.text.toString()
            val password = binding.passwordEdit.text.toString()

            if (validateInputs(email, password)) {
                // Login logic here
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        binding.signupText.setOnClickListener {
            // Navigate to signup
        }

        binding.forgotPassword.setOnClickListener {
            Snackbar.make(binding.root, "Reset link sent!", Snackbar.LENGTH_SHORT).show()
        }

        binding.emailEdit.doAfterTextChanged {
            binding.emailInput.error = null
        }

        binding.passwordEdit.doAfterTextChanged {
            binding.passwordInput.error = null
        }
    }

    private fun validateInputs(email: String, password: String): Boolean {
        var isValid = true

        if (!email.contains("@")) {
            binding.emailInput.error = "Valid email required"
            isValid = false
        }

        if (password.length < 6) {
            binding.passwordInput.error = "Min 6 characters"
            isValid = false
        }

        return isValid
    }
}