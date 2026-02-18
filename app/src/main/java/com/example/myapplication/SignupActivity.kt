package com.example.myapplication.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.myapplication.R
import com.example.myapplication.databinding.ActivitySignupBinding
import com.example.myapplication.ui.main.MainActivity

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupAnimations()
        setupListeners()
    }

    private fun setupAnimations() {
        binding.signupCard.startAnimation(
            AnimationUtils.loadAnimation(this, R.anim.slide_in_right)
        )
    }

    private fun setupListeners() {
        binding.signupButton.setOnClickListener {
            val name = binding.nameEdit.text.toString()
            val email = binding.emailEdit.text.toString()
            val password = binding.passwordEdit.text.toString()
            val confirmPassword = binding.confirmPasswordEdit.text.toString()

            if (validateInputs(name, email, password, confirmPassword)) {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        binding.loginText.setOnClickListener {
            finish()
        }

        binding.nameEdit.doAfterTextChanged { binding.nameInput.error = null }
        binding.emailEdit.doAfterTextChanged { binding.emailInput.error = null }
        binding.passwordEdit.doAfterTextChanged { binding.passwordInput.error = null }
        binding.confirmPasswordEdit.doAfterTextChanged {
            binding.confirmPasswordInput.error = null
        }
    }

    private fun validateInputs(
        name: String,
        email: String,
        password: String,
        confirmPassword: String
    ): Boolean {
        var isValid = true

        if (name.isBlank()) {
            binding.nameInput.error = "Name required"
            isValid = false
        }

        if (!email.contains("@")) {
            binding.emailInput.error = "Valid email required"
            isValid = false
        }

        if (password.length < 6) {
            binding.passwordInput.error = "Min 6 characters"
            isValid = false
        }

        if (password != confirmPassword) {
            binding.confirmPasswordInput.error = "Passwords don't match"
            isValid = false
        }

        return isValid
    }
}