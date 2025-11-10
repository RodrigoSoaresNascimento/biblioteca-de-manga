package com.example.projeto_bibliotecaddm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val dao = UsuarioDAO(this)

        val btnGerenciarContas = findViewById<Button>(R.id.btnGerenciarContas)
        btnGerenciarContas.setOnClickListener {
            val intent = Intent(this, ExcluirContaActivity::class.java)
            startActivity(intent)
        }

        if (!dao.emailExiste("admin@teste.com")) {
            val usuarioTeste = Usuario(
                id_usuario = 0,
                nome = "Administrador",
                email = "admin@teste.com",
                senha = "123456",
                tipo = "admin"
            )
            dao.inserir(usuarioTeste)
        }

        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtSenha = findViewById<EditText>(R.id.edtSenha)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        val btnCriarConta = findViewById<Button>(R.id.btnCriarConta)
        btnCriarConta.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        btnLogin.setOnClickListener {
            val email = edtEmail.text.toString()
            val senha = edtSenha.text.toString()

            val usuario = dao.autenticar(email, senha)

            if (usuario != null) {
                Toast.makeText(this, "Bem-vindo, ${usuario.nome}", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Email ou senha inválidos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}