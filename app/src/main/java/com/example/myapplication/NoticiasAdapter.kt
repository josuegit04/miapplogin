package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class NoticiasAdapter(
    private val listaNoticias: List<Noticia>,
    private val onItemClick: (Noticia) -> Unit
) : RecyclerView.Adapter<NoticiasAdapter.NoticiaViewHolder>() {

    class NoticiaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titulo: TextView = view.findViewById(R.id.tvTituloNoticia)
        val bajada: TextView = view.findViewById(R.id.tvBajadaNoticia)
        val autor: TextView = view.findViewById(R.id.tvAutorNoticia)
        val imagen: ImageView = view.findViewById(R.id.ivImagenNoticia) // Referencia a la imagen
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_noticia, parent, false)
        return NoticiaViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticia = listaNoticias[position]

        holder.titulo.text = noticia.titulo
        holder.bajada.text = noticia.bajada
        holder.autor.text = "Por: ${noticia.autor}"

        if (noticia.urlImagen.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(noticia.urlImagen)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_delete)
                .into(holder.imagen)
        } else {
            holder.imagen.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.itemView.setOnClickListener {
            onItemClick(noticia)
        }
    }

    override fun getItemCount() = listaNoticias.size
}