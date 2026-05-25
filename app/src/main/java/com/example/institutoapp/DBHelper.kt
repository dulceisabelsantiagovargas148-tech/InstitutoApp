package com.example.institutoapp

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "Instituto.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase?) {

        db?.execSQL(
            "CREATE TABLE asistencia(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nombre TEXT," +
                    "carrera TEXT," +
                    "asistencia TEXT)"
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {

        db?.execSQL("DROP TABLE IF EXISTS asistencia")
        onCreate(db)
    }

    fun insertar(
        nombre: String,
        carrera: String,
        asistencia: String
    ): Boolean {

        val db = this.writableDatabase
        val values = ContentValues()

        values.put("nombre", nombre)
        values.put("carrera", carrera)
        values.put("asistencia", asistencia)

        val resultado = db.insert(
            "asistencia",
            null,
            values
        )

        return resultado != -1L
    }

    fun consultar(): Cursor {

        val db = this.readableDatabase

        return db.rawQuery(
            "SELECT * FROM asistencia",
            null
        )
    }

    fun actualizar(
        id: String,
        nombre: String,
        carrera: String,
        asistencia: String
    ): Boolean {

        val db = this.writableDatabase
        val values = ContentValues()

        values.put("nombre", nombre)
        values.put("carrera", carrera)
        values.put("asistencia", asistencia)

        val resultado = db.update(
            "asistencia",
            values,
            "id=?",
            arrayOf(id)
        )

        return resultado > 0
    }

    fun eliminar(id: String): Boolean {

        val db = this.writableDatabase

        val resultado = db.delete(
            "asistencia",
            "id=?",
            arrayOf(id)
        )

        return resultado > 0
    }
}