package com.example.projeto_bibliotecaddm

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "manga.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE usuarios (
                id_usuario INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                email TEXT UNIQUE NOT NULL,
                senha TEXT NOT NULL,
                tipo TEXT NOT NULL DEFAULT 'normal'
            );
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE admins (
                id_usuario INTEGER PRIMARY KEY,
                permissao_nivel INTEGER DEFAULT 1,
                FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
            );
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE mangas (
                id_manga INTEGER PRIMARY KEY AUTOINCREMENT,
                titulo TEXT NOT NULL,
                genero TEXT,
                autor TEXT
            );
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE favoritos (
                id_usuario INTEGER,
                id_manga INTEGER,
                PRIMARY KEY (id_usuario, id_manga),
                FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario),
                FOREIGN KEY (id_manga) REFERENCES mangas(id_manga)
            );
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE leituras (
                id_usuario INTEGER,
                id_manga INTEGER,
                data_leitura DATE,
                nota INTEGER,
                PRIMARY KEY (id_usuario, id_manga),
                FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario),
                FOREIGN KEY (id_manga) REFERENCES mangas(id_manga)
            );
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS leituras")
        db.execSQL("DROP TABLE IF EXISTS favoritos")
        db.execSQL("DROP TABLE IF EXISTS mangas")
        db.execSQL("DROP TABLE IF EXISTS admins")
        db.execSQL("DROP TABLE IF EXISTS usuarios")
        onCreate(db)
    }
}