package com.tuempresa.monitoreoapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tuempresa.monitoreoapp.auth.LoginActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Simple redirection to Login on first run
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
