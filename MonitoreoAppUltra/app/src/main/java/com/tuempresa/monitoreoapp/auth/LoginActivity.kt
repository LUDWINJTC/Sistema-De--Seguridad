package com.tuempresa.monitoreoapp.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.tuempresa.monitoreoapp.MainActivity
import com.tuempresa.monitoreoapp.R
import com.tuempresa.monitoreoapp.repository.FirebaseRepository
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)

        findViewById<View>(R.id.btnLogin).setOnClickListener {
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString().trim()
            FirebaseRepository.login(email, pass) { ok, error ->
                if (ok) {
                    // store UID for service
                    FirebaseRepository.currentUid = FirebaseAuth.getInstance().uid
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else {
                    // TODO: show error (Toast)
                }
            }
        }

        findViewById<View>(R.id.btnGoRegister).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
