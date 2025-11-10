package com.example.projeto_bibliotecaddm

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class UsuarioDAO(context: Context) : SQLiteOpenHelper(context, "banco.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val sql = """
            CREATE TABLE IF NOT EXISTS usuarios (
                id_usuario INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT,
                email TEXT,
                senha TEXT,
                tipo TEXT
            )
        """.trimIndent()
        db.execSQL(sql)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS usuarios")
        onCreate(db)
    }

    fun inserir(usuario: Usuario): Long {
        val values = ContentValues().apply {
            put("nome", usuario.nome)
            put("email", usuario.email)
            put("senha", usuario.senha)
            put("tipo", usuario.tipo)
        }
        return writableDatabase.insert("usuarios", null, values)
    }

    fun autenticar(email: String, senha: String): Usuario? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM usuarios WHERE email = ? AND senha = ?",
            arrayOf(email, senha)
        )
        val usuario: Usuario? = if (cursor.moveToFirst()) {
            Usuario(
                id_usuario = cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")),
                nome = cursor.getString(cursor.getColumnIndexOrThrow("nome")),
                email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                senha = cursor.getString(cursor.getColumnIndexOrThrow("senha")),
                tipo = cursor.getString(cursor.getColumnIndexOrThrow("tipo"))
            )
        } else {
            null
        }
        cursor.close()
        return usuario
    }

    fun emailExiste(email: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT id_usuario FROM usuarios WHERE email = ?", arrayOf(email))
        val existe = cursor.count > 0
        cursor.close()
        return existe
    }

    fun buscarTodosEmails(): List<String> {
        val lista = mutableListOf<String>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT email FROM usuarios", null)
        if (cursor.moveToFirst()) {
            do {
                lista.add(cursor.getString(0))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }

    fun buscarPorEmail(email: String): Usuario? {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM usuarios WHERE email = ?", arrayOf(email))
        var usuario: Usuario? = null
        if (cursor.moveToFirst()) {
            usuario = Usuario(
                id_usuario = cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")),
                nome = cursor.getString(cursor.getColumnIndexOrThrow("nome")),
                email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                senha = cursor.getString(cursor.getColumnIndexOrThrow("senha")),
                tipo = cursor.getString(cursor.getColumnIndexOrThrow("tipo"))
            )
        }
        cursor.close()
        return usuario
    }

    fun excluir(email: String): Int {
        return writableDatabase.delete("usuarios", "email = ?", arrayOf(email))
    }
}
