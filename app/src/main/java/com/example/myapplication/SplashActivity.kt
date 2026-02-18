package com.example.myapplication.ui.splash

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.R
import com.example.myapplication.data.local.DataStorageManager
import com.example.myapplication.ui.auth.LoginActivity
import com.example.myapplication.ui.main.MainActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val dataStoreManager = DataStorageManager(this)

        lifecycleScope.launch {
            delay(2000)

            val isLoggedIn = dataStoreManager.isLoggedIn.first()

            val intent = Intent(
                this@SplashActivity,
                if (isLoggedIn) MainActivity::class.java else LoginActivity::class.java
            )
            startActivity(intent)
            finish()
        }
    }
}