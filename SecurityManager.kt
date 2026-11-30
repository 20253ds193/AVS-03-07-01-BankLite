package com.example.banklite

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import java.security.MessageDigest

class SecurityManager(private val context: Context) {

    // 1. Cifrado SHA-256 para proteger la contraseña
    fun hashContrasena(contrasena: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(contrasena.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    // 2. Almacenamiento cifrado con AES-256 (EncryptedSharedPreferences)
    fun guardarSesionSegura(usuario: String, contrasena: String) {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        val sharedPreferences = EncryptedSharedPreferences.create(
            context,
            "SesionSeguraBankLite",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

        val contrasenaCifrada = hashContrasena(contrasena)

        sharedPreferences.edit().apply {
            putString("usuario", usuario)
            putString("password_hash", contrasenaCifrada)
            apply()
        }
    }
}