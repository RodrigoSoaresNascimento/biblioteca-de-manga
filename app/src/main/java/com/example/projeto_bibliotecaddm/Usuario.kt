package com.example.projeto_bibliotecaddm

data class Usuario(
    val id_usuario: Int = 0,
    val nome: String,
    val email: String,
    val senha: String,
    val tipo: String = "normal"
)