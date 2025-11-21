package com.tuempresa.monitoreoapp.sos

import com.tuempresa.monitoreoapp.repository.FirebaseRepository

object SosManager {
    fun activarSos(uid: String, mensaje: String) {
        FirebaseRepository.crearAlertaSos(uid, "SOS", mensaje)
        // Optionally: trigger FCM topic publish via cloud function
    }
}
