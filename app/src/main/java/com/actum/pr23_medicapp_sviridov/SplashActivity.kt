package com.actum.pr23_medicapp_sviridov

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ПЕРЕХОД НА ЭКРАН ОНБОРДИНГА ВМЕСТО MAINACTIVITY
        val intent = Intent(this, OnboardingActivity::class.java)
        startActivity(intent)
        finish()
    }
}