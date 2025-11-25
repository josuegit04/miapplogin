package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class VerNoticiaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ver_noticia)

        val tvTitulo = findViewById<TextView>(R.id.tvTituloDetalle)
        val tvDatos = findViewById<TextView>(R.id.tvDatosDetalle)
        val tvBajada = findViewById<TextView>(R.id.tvBajadaDetalle)
        val tvCuerpo = findViewById<TextView>(R.id.tvCuerpoDetalle)
        val btnVolver = findViewById<Button>(R.id.btnVolverDetalle)
        val ivImagen = findViewById<ImageView>(R.id.ivImagenDetalle) // La imagen donde saldrá la foto

        val titulo = intent.getStringExtra("titulo") ?: "Sin Título"
        val bajada = intent.getStringExtra("bajada") ?: ""
        val cuerpo = intent.getStringExtra("cuerpo") ?: "Sin contenido"
        val autor = intent.getStringExtra("autor") ?: "Anónimo"
        val fecha = intent.getStringExtra("fecha") ?: ""
        val urlImagen = intent.getStringExtra("urlImagen") // Recibimos la URL

        tvTitulo.text = titulo
        tvBajada.text = bajada
        tvCuerpo.text = cuerpo
        tvDatos.text = "Por: $autor  |  Fecha: $fecha"

        if (!urlImagen.isNullOrEmpty()) {
            Glide.with(this)
                .load(urlImagen)
                .placeholder(android.R.drawable.ic_menu_gallery) // Se ve mientras carga
                .error(android.R.drawable.ic_delete) // Se ve la "X" si falla la carga
                .into(ivImagen)
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}