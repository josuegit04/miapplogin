package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class PerfilActivity : AppCompatActivity() {

    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        val tvNombre = findViewById<TextView>(R.id.tvNombrePerfil)
        val tvCorreo = findViewById<TextView>(R.id.tvCorreoPerfil)
        val btnLogout = findViewById<Button>(R.id.btnLogoutPerfil)
        val btnVolver = findViewById<Button>(R.id.btnVolverPerfil)

        val usuario = auth.currentUser
        if (usuario != null) {
            tvCorreo.text = usuario.email
            tvNombre.text = usuario.displayName ?: "Usuario"
        }

        btnLogout.setOnClickListener {
            auth.signOut()

            val intent = Intent(this, Login::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        btnVolver.setOnClickListener { finish() }
    }
}