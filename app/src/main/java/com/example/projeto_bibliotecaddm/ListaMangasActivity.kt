package com.example.projeto_bibliotecaddm

import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaMangasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_mangas)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val categoria = intent.getStringExtra("categoria") ?: ""
        val lista = DadosManga.filtrarPorCategoria(categoria)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerLista)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = MangaAdapter(lista)

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        btnVoltar.setOnClickListener {
            finish()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}

