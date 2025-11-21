package com.tuempresa.monitoreoapp.modelo

data class User(
    val uid: String = "",
    val nombre: String = "",
    val email: String = "",
    val rol: String = "estudiante"
)
