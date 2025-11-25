package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class Registrarse : AppCompatActivity() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.registrarse)

        val etNombre = findViewById<EditText>(R.id.editTextFullName)
        val etEmail = findViewById<EditText>(R.id.editTextEmailRegister)
        val etPass = findViewById<EditText>(R.id.editTextPasswordRegister)
        val etConfPass = findViewById<EditText>(R.id.editTextConfirmPassword)
        val btnRegister = findViewById<Button>(R.id.buttonRegister)
        val btnBack = findViewById<Button>(R.id.buttonBack)

        btnBack.setOnClickListener { finish() }

        btnRegister.setOnClickListener {
            val nombre = etNombre.text.toString()
            val email = etEmail.text.toString()
            val pass = etPass.text.toString()
            val confPass = etConfPass.text.toString()

            if (nombre.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                showAlert("Error", "Faltan datos (Nombre, Correo o Contraseña)")
                return@setOnClickListener
            }

            if (pass != confPass) {
                showAlert("Error", "Las contraseñas no coinciden")
                return@setOnClickListener
            }

            if (pass.length < 6) {
                showAlert("Error", "La contraseña debe tener al menos 6 caracteres")
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener { authResult ->

                    val uid = authResult.user?.uid ?: "sin_id"

                    val usuarioNuevo = hashMapOf(
                        "uid" to uid,
                        "nombre" to nombre,
                        "email" to email
                    )

                    db.collection("usuarios")
                        .document(uid)
                        .set(usuarioNuevo)
                        .addOnSuccessListener {
                            AlertDialog.Builder(this)
                                .setTitle("¡Bienvenido!")
                                .setMessage("Cuenta creada y guardada exitosamente.")
                                .setPositiveButton("Ir al Login") { _, _ ->
                                    finish()
                                }
                                .show()
                        }
                        .addOnFailureListener { e ->
                            showAlert("Advertencia", "Usuario creado, pero hubo un error al guardar datos: ${e.message}")
                        }
                }
                .addOnFailureListener { e ->
                    showAlert("Error al registrar", e.message ?: "Error desconocido")
                }
        }
    }

    private fun showAlert(t: String, m: String) {
        AlertDialog.Builder(this).setTitle(t).setMessage(m).setPositiveButton("Ok", null).show()
    }
}