package com.example.myapplication

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class Clave : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.recuperar_clave)

        val etEmail = findViewById<EditText>(R.id.editTextEmailForgot)
        val btnSend = findViewById<Button>(R.id.buttonSendInstructions)
        val btnBack = findViewById<Button>(R.id.buttonBack)

        btnBack.setOnClickListener { finish() }

        btnSend.setOnClickListener {
            val email = etEmail.text.toString()

            if (email.isEmpty() || !email.contains("@")) {
                showAlert("Error", "Por favor ingresa un correo válido")
                return@setOnClickListener
            }

            Handler(Looper.getMainLooper()).postDelayed({
                val nuevaClave = generarClaveAleatoria()
                mostrarNuevaClave(email, nuevaClave)
            }, 1500)
        }
    }

    private fun generarClaveAleatoria(): String {
        val caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789#$%"
        return (1..8)
            .map { caracteres.random() }
            .joinToString("")
    }

    private fun mostrarNuevaClave(email: String, clave: String) {
        AlertDialog.Builder(this)
            .setTitle("Recuperación Exitosa")
            .setMessage("Usuario validado: $email\n\nTu nueva contraseña temporal asignada es:\n\n$clave\n\n(Simulación: Cópiala para ingresar)")
            .setPositiveButton("Ir al Login") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }

    private fun showAlert(t: String, m: String) {
        AlertDialog.Builder(this).setTitle(t).setMessage(m).setPositiveButton("Ok", null).show()
    }
}