package com.example.myapplication3

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/**
 * Gestor de la base de datos SQLite para el almacenamiento local de medidores.
 */
class DBHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "medidores.db"
        private const val DATABASE_VERSION = 1

        const val TABLE_MEDIDORES = "medidores"
        const val COLUMN_ID = "id"
        const val COLUMN_CODIGO = "codigo_medidor"
        const val COLUMN_NUMERO = "numero_medidor"
        const val COLUMN_BARRIO = "barrio"
        const val COLUMN_LATITUD = "latitud"
        const val COLUMN_LONGITUD = "longitud"
        const val COLUMN_FECHA = "fecha"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE $TABLE_MEDIDORES (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_CODIGO TEXT NOT NULL,
                $COLUMN_NUMERO TEXT NOT NULL,
                $COLUMN_BARRIO TEXT NOT NULL,
                $COLUMN_LATITUD REAL NOT NULL,
                $COLUMN_LONGITUD REAL NOT NULL,
                $COLUMN_FECHA TEXT NOT NULL
            );
        """.trimIndent()
        db.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_MEDIDORES")
        onCreate(db)
    }

    /**
     * Inserta un nuevo registro de medidor en SQLite.
     */
    fun insertar(medidor: Medidor): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_CODIGO, medidor.codigoMedidor)
            put(COLUMN_NUMERO, medidor.numeroMedidor)
            put(COLUMN_BARRIO, medidor.barrio)
            put(COLUMN_LATITUD, medidor.latitud)
            put(COLUMN_LONGITUD, medidor.longitud)
            put(COLUMN_FECHA, medidor.fecha)
        }
        val id = db.insert(TABLE_MEDIDORES, null, values)
        db.close()
        return id
    }

    /**
     * Obtiene el registro más reciente almacenado para un código determinado (para autocompletado).
     */
    fun obtenerUltimoPorCodigo(codigo: String): Medidor? {
        val lista = buscarPorCodigo(codigo)
        return lista.firstOrNull()
    }

    /**
     * Devuelve todos los registros guardados ordenados cronológicamente (más recientes primero).
     */
    fun obtenerTodos(): List<Medidor> {
        val lista = mutableListOf<Medidor>()
        val db = this.readableDatabase

        // Ordenamiento por fecha YYYY-MM-DD e ID descendente
        val query = """
            SELECT * FROM $TABLE_MEDIDORES
            ORDER BY 
                ('20' || substr($COLUMN_FECHA, 7, 2) || '-' || substr($COLUMN_FECHA, 4, 2) || '-' || substr($COLUMN_FECHA, 1, 2)) DESC,
                $COLUMN_ID DESC
        """.trimIndent()

        val cursor: Cursor = db.rawQuery(query, null)
        if (cursor.moveToFirst()) {
            do {
                val medidor = extraerMedidorDeCursor(cursor)
                lista.add(medidor)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }

    /**
     * Filtra los registros por código de medidor.
     */
    fun buscarPorCodigo(codigo: String): List<Medidor> {
        val lista = mutableListOf<Medidor>()
        val db = this.readableDatabase

        val query = """
            SELECT * FROM $TABLE_MEDIDORES
            WHERE $COLUMN_CODIGO = ?
            ORDER BY 
                ('20' || substr($COLUMN_FECHA, 7, 2) || '-' || substr($COLUMN_FECHA, 4, 2) || '-' || substr($COLUMN_FECHA, 1, 2)) DESC,
                $COLUMN_ID DESC
        """.trimIndent()

        val cursor: Cursor = db.rawQuery(query, arrayOf(codigo))
        if (cursor.moveToFirst()) {
            do {
                val medidor = extraerMedidorDeCursor(cursor)
                lista.add(medidor)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }

    private fun extraerMedidorDeCursor(cursor: Cursor): Medidor {
        val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
        val codigo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CODIGO))
        val numero = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NUMERO))
        val barrio = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BARRIO))
        val latitud = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_LATITUD))
        val longitud = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_LONGITUD))
        val fecha = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA))

        return Medidor(id, codigo, numero, barrio, latitud, longitud, fecha)
    }
}