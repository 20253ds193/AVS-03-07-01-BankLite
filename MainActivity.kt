package com.example.banklite

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var securityManager: SecurityManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        securityManager = SecurityManager(this)

        // Prueba con caracteres especiales: ya no crashea
        iniciarSesion("usuario1", "Pass#123$")
    }

    fun iniciarSesion(usuario: String, contrasena: String): Boolean {
        // Validación segura: acepta caracteres especiales sin valores nulos
        if (usuario.isBlank() || contrasena.length < 8) {
            Log.w("BankLiteAuth", "Credenciales inválidas")
            return false
        }

        // Delegamos el cifrado y guardado a la clase refactorizada
        securityManager.guardarSesionSegura(usuario, contrasena)
        Log.i("BankLiteAuth", "Sesión iniciada y cifrada correctamente")
        return true
    }
}