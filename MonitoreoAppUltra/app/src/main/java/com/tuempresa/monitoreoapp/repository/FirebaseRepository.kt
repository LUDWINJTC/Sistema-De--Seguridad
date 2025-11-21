package com.tuempresa.monitoreoapp.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.firestore.FirebaseFirestore
import com.tuempresa.monitoreoapp.modelo.User

object FirebaseRepository {
    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    private val rtdb = FirebaseDatabase.getInstance().reference

    var currentUid: String? = null

    fun registrarUsuario(user: User, password: String, onComplete: (Boolean, String?) -> Unit) {
        auth.createUserWithEmailAndPassword(user.email, password)
            .addOnSuccessListener { res ->
                val uid = res.user!!.uid
                val userWithId = user.copy(uid = uid)
                firestore.collection("usuarios").document(uid).set(userWithId)
                    .addOnSuccessListener { onComplete(true, null) }
                    .addOnFailureListener { e -> onComplete(false, e.message) }
            }
            .addOnFailureListener { e -> onComplete(false, e.message) }
    }

    fun login(email: String, password: String, onComplete: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { onComplete(true, null) }
            .addOnFailureListener { e -> onComplete(false, e.message) }
    }

    fun enviarUbicacionRealtime(uid: String, lat: Double, lon: Double) {
        val data = mapOf("lat" to lat, "lon" to lon, "timestamp" to System.currentTimeMillis())
        rtdb.child("ubicaciones").child(uid).setValue(data)
    }

    fun crearAlertaSos(uid: String, tipo: String, mensaje: String) {
        val alerta = mapOf("uid" to uid, "tipo" to tipo, "mensaje" to mensaje, "timestamp" to System.currentTimeMillis())
        firestore.collection("alertas").add(alerta)
    }
}
