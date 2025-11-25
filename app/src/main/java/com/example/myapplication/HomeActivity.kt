package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.firestore.FirebaseFirestore

class HomeActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var db: FirebaseFirestore
    private lateinit var adapter: NoticiasAdapter
    private val listaNoticias = mutableListOf<Noticia>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        db = FirebaseFirestore.getInstance()

        val btnPerfil = findViewById<ImageButton>(R.id.btnIrAPerfil)
        btnPerfil.setOnClickListener {
            val intent = Intent(this, PerfilActivity::class.java)
            startActivity(intent)
        }

        recycler = findViewById(R.id.recyclerNoticias)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = NoticiasAdapter(listaNoticias) { noticia ->
            val intent = Intent(this, VerNoticiaActivity::class.java)
            intent.putExtra("titulo", noticia.titulo)
            intent.putExtra("bajada", noticia.bajada)
            intent.putExtra("cuerpo", noticia.cuerpo)
            intent.putExtra("autor", noticia.autor)
            intent.putExtra("fecha", noticia.fecha)
            intent.putExtra("urlImagen", noticia.urlImagen)
            startActivity(intent)
        }
        recycler.adapter = adapter

        cargarNoticiasDeFirebase()

        val fab = findViewById<FloatingActionButton>(R.id.fabAgregar)
        fab.setOnClickListener {
            val intent = Intent(this, AgregarNoticia::class.java)
            startActivity(intent)
        }
    }

    private fun cargarNoticiasDeFirebase() {
        db.collection("noticias")
            .addSnapshotListener { snapshots, e ->
                if (e != null) {
                    Toast.makeText(this, "Error al cargar: ${e.message}", Toast.LENGTH_SHORT).show()
                    return@addSnapshotListener
                }

                listaNoticias.clear()
                if (snapshots != null) {
                    for (document in snapshots) {
                        val noticia = document.toObject(Noticia::class.java)
                        noticia.id = document.id
                        listaNoticias.add(noticia)
                    }
                }
                adapter.notifyDataSetChanged()
            }
    }
}