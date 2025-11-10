package com.example.projeto_bibliotecaddm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val btnShonen = findViewById<Button>(R.id.button)
        val btnSeinen = findViewById<Button>(R.id.button3)

        val mangaAlice = Manga(
            titulo = "Alice in Borderland",
            genero = "Kodomo",
            autor = "Haro Aso",
            descricao = "Ryohei Arisu é transportado para um mundo paralelo onde precisa participar de jogos mortais para sobreviver.",
            capaResId = R.drawable.alice_in_borderland,
            paginaResId = R.drawable.alice_in_borderland,
            imagemResId = R.drawable.alice_in_borderland
        )

        val imgAlice = findViewById<ImageView>(R.id.imgDestaque)
        imgAlice.setOnClickListener {

            val intent = Intent(this, DetalheActivity::class.java)
            intent.putExtra("titulo", mangaAlice.titulo)
            intent.putExtra("genero", mangaAlice.genero)
            intent.putExtra("autor", mangaAlice.autor)
            intent.putExtra("descricao", mangaAlice.descricao)
            intent.putExtra("imagemResId", mangaAlice.imagemResId)
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        val ids = listOf(
            R.id.imgGolgo13,
            R.id.imgNaruto,
            R.id.imgDoraemon,
            R.id.imgDragonBall,
            R.id.imgOnePiece
        )

        for (id in ids) {
            val img = findViewById<ImageView>(id)
            img.setOnClickListener {
                val tag = img.tag?.toString()
                if (tag != null && tag.contains("|")) {
                    val partes = tag.split("|")
                    if (partes.size == 3) {
                        val intent = Intent(this, DetalheActivity::class.java)
                        intent.putExtra("titulo", partes[0])
                        intent.putExtra("genero", partes[1])
                        intent.putExtra("autor", partes[2])
                        val imagemResId = resources.getIdentifier(getImageNameFromId(id), "drawable", packageName)
                        intent.putExtra("imagemResId", imagemResId)
                        startActivity(intent)
                    }
                }
            }
        }

        setupCategoriaButtons()
    }

    private fun setupCategoriaButtons() {
        val botoes = mapOf(
            R.id.button to "Shonen",
            R.id.button2 to "Shoujo",
            R.id.button3 to "Seinen",
            R.id.button8 to "Josei",
            R.id.button4 to "Kodomo"
        )

        for ((id, categoria) in botoes) {
            findViewById<Button>(id).setOnClickListener {
                val intent = Intent(this, ListaMangasActivity::class.java)
                intent.putExtra("categoria", categoria)
                startActivity(intent)
            }
        }
    }

    private fun getImageNameFromId(id: Int): String {
        return when (id) {
            R.id.imgNaruto -> "naruto"
            R.id.imgDragonBall -> "dragon_ball"
            R.id.imgOnePiece -> "one_pice"
            R.id.imgDoraemon -> "doraemon"
            R.id.imgGolgo13 -> "golgo13"
            R.id.imgDestaque -> "img_destaque"
            else -> "default_image"
        }
    }
}
