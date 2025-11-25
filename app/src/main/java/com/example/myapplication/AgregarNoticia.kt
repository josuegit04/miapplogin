package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AgregarNoticia : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_noticia)

        val etTitulo = findViewById<EditText>(R.id.etTitulo)
        val etBajada = findViewById<EditText>(R.id.etBajada)
        val etAutor = findViewById<EditText>(R.id.etAutor)
        val etCuerpo = findViewById<EditText>(R.id.etCuerpo)
        val etUrlImagen = findViewById<EditText>(R.id.etUrlImagen) // Referencia a la imagen
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        btnVolver.setOnClickListener { finish() }

        btnGuardar.setOnClickListener {
            val titulo = etTitulo.text.toString()
            val bajada = etBajada.text.toString()
            val autor = etAutor.text.toString()
            val cuerpo = etCuerpo.text.toString()
            val urlImagen = etUrlImagen.text.toString()

            if (titulo.isEmpty() || bajada.isEmpty() || autor.isEmpty() || cuerpo.isEmpty()) {
                showAlert("Error", "Completa todos los campos obligatorios")
                return@setOnClickListener
            }

            guardarEnFirestore(titulo, bajada, autor, cuerpo, urlImagen)
        }
    }

    private fun guardarEnFirestore(titulo: String, bajada: String, autor: String, cuerpo: String, urlImagen: String) {

        val fecha = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

        val noticiaNueva = hashMapOf(
            "titulo" to titulo,
            "bajada" to bajada,
            "autor" to autor,
            "cuerpo" to cuerpo,
            "fecha" to fecha,
            "urlImagen" to urlImagen
        )

        db.collection("noticias")
            .add(noticiaNueva)
            .addOnSuccessListener {
                Toast.makeText(this, "Noticia Guardada!", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                showAlert("Error", "No se pudo guardar: ${e.message}")
            }
    }

    private fun showAlert(t: String, m: String) {
        AlertDialog.Builder(this).setTitle(t).setMessage(m).setPositiveButton("Ok", null).show()
    }
}