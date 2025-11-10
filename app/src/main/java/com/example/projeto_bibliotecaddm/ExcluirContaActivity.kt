package com.example.projeto_bibliotecaddm

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ExcluirContaActivity : AppCompatActivity() {

    private lateinit var listViewUsuarios: ListView
    private lateinit var edtEmail: EditText
    private lateinit var edtSenha: EditText
    private lateinit var btnExcluir: Button
    private lateinit var dao: UsuarioDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_excluir_conta)

        val btnVoltarlogin = findViewById<Button>(R.id.btnVoltarLogin)
        btnVoltarlogin.setOnClickListener {
            finish()
        }


        listViewUsuarios = findViewById(R.id.listUsuarios)
        edtEmail = findViewById(R.id.edtEmailExcluir)
        edtSenha = findViewById(R.id.edtSenhaExcluir)
        btnExcluir = findViewById(R.id.btnExcluirConta)
        dao = UsuarioDAO(this)

        carregarListaDeUsuarios()

        btnExcluir.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            val senha = edtSenha.text.toString().trim()

            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha email e senha", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val usuario = dao.buscarPorEmail(email)

            if (usuario != null && usuario.senha == senha) {
                val linhasAfetadas = dao.excluir(email)
                if (linhasAfetadas > 0) {
                    Toast.makeText(this, "Conta excluída com sucesso!", Toast.LENGTH_SHORT).show()
                    edtEmail.text.clear()
                    edtSenha.text.clear()
                    carregarListaDeUsuarios()
                } else {
                    Toast.makeText(this, "Erro ao excluir a conta", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Email ou senha incorretos!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun carregarListaDeUsuarios() {
        val listaEmails = dao.buscarTodosEmails()
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaEmails)
        listViewUsuarios.adapter = adapter
    }
}