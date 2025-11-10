package com.example.projeto_bibliotecaddm

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MangaAdapter(private val lista: List<Manga>) :
    RecyclerView.Adapter<MangaAdapter.MangaViewHolder>() {

    class MangaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagem = itemView.findViewById<ImageView>(R.id.imgCapa)
        val titulo = itemView.findViewById<TextView>(R.id.txtTitulo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MangaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_manga, parent, false)
        return MangaViewHolder(view)
    }

    override fun onBindViewHolder(holder: MangaViewHolder, position: Int) {
        val manga = lista[position]
        holder.titulo.text = manga.titulo
        holder.imagem.setImageResource(manga.capaResId)

        holder.imagem.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetalheActivity::class.java).apply {
                putExtra("titulo", manga.titulo)
                putExtra("descricao", manga.descricao)
                putExtra("autor", manga.autor)
                putExtra("genero", manga.genero)
                putExtra("imagemResId", manga.capaResId)
                putExtra("descricao", manga.descricao)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = lista.size
}
