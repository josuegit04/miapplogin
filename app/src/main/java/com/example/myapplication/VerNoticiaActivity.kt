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
        val ivImagen = findViewById<ImageView>(R.id.ivImagenDetalle)


        val btnVolver = findViewById<android.view.View>(R.id.btnVolverDetalle)

        val titulo = intent.getStringExtra("titulo") ?: "Sin Título"
        val bajada = intent.getStringExtra("bajada") ?: ""
        val cuerpo = intent.getStringExtra("cuerpo") ?: "Sin contenido disponible."
        val autor = intent.getStringExtra("autor") ?: "Anónimo"
        val fecha = intent.getStringExtra("fecha") ?: ""
        val urlImagen = intent.getStringExtra("urlImagen")

        tvTitulo.text = titulo
        tvBajada.text = bajada
        tvCuerpo.text = cuerpo
        tvDatos.text = "Por: $autor  |  Fecha: $fecha"

        if (!urlImagen.isNullOrEmpty()) {
            try {
                Glide.with(this)
                    .load(urlImagen)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_delete)
                    .centerCrop()
                    .into(ivImagen)
            } catch (e: Exception) {
                ivImagen.setImageResource(android.R.drawable.ic_delete)
            }
        } else {
            ivImagen.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}