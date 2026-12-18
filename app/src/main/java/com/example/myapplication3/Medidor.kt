package com.example.myapplication3

/**
 * Modelo de datos que representa un registro individual de medidor en la base de datos SQLite.
 */
data class Medidor(
    val id: Int = 0,
    val codigoMedidor: String,
    val numeroMedidor: String,
    val barrio: String,
    val latitud: Double,
    val longitud: Double,
    val fecha: String
)