MonitoreoAppUltra - Versión Ultra Completa (esqueleto funcional)
---------------------------------------------------------------
Pasos rápidos para ejecutar en Android Studio:
1) Abrir Android Studio -> Open -> seleccionar la carpeta MonitoreoAppUltra.
2) Reemplazar app/google-services.json por el de tu proyecto Firebase.
3) Reemplazar REPLACE_WITH_YOUR_GOOGLE_MAPS_API_KEY en strings.xml.
4) Ejecutar build (asegúrate de tener SDK y Google Play Services).
5) Probar en dispositivo físico para servicios de ubicación y SMS.

Qué incluye este ZIP:
- Login / Register con Firebase (integración: debes añadir google-services.json)
- Servicio de ubicación foreground que actualiza Realtime Database
- Mapa que muestra posiciones desde RealtimeDB
- Botón SOS (UI) y manager para crear alertas en Firestore
- Estructura de carpetas, Gradle config, placeholders
