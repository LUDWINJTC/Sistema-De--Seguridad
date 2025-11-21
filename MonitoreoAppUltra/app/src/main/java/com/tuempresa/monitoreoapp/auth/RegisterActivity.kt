package com.tuempresa.monitoreoapp.auth

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.tuempresa.monitoreoapp.R
import com.tuempresa.monitoreoapp.modelo.User
import com.tuempresa.monitoreoapp.repository.FirebaseRepository

class RegisterActivity : AppCompatActivity() {

    private lateinit var etName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmailReg)
        etPassword = findViewById(R.id.etPasswordReg)

        findViewById<View>(R.id.btnRegister).setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString().trim()
            val user = User(uid = "", nombre = name, email = email, rol = "estudiante")
            FirebaseRepository.registrarUsuario(user, pass) { ok, error ->
                if (ok) {
                    // registered
                    finish()
                } else {
                    // TODO: show error
                }
            }
        }
    }
}
