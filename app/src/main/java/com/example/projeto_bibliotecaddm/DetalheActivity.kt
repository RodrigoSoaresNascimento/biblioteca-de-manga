package com.example.projeto_bibliotecaddm

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalheActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhe)

        val txtTitulo = findViewById<TextView>(R.id.txtTituloDetalhe)
        val txtGenero = findViewById<TextView>(R.id.txtGeneroDetalhe)
        val txtAutor = findViewById<TextView>(R.id.txtAutorDetalhe)
        val imgCapa = findViewById<ImageView>(R.id.imgCapaDetalhe)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        val titulo = intent.getStringExtra("titulo") ?: "Sem título"
        val genero = intent.getStringExtra("genero") ?: "Desconhecido"
        val autor = intent.getStringExtra("autor") ?: "Desconhecido"
        val imagemResId = intent.getIntExtra("imagemResId", 0)

        txtTitulo.text = titulo
        txtGenero.text = "Gênero: $genero"
        txtAutor.text = "Autor: $autor"
        imgCapa.setImageResource(imagemResId)

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}
