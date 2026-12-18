package com.example.myapplication3

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Ejercicio 2: Tarjeta de Noticia utilizando RelativeLayout.
 * Demuestra posicionamiento relativo (layout_toEndOf, layout_below, layout_alignBottom).
 */
class Ejercicio2Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ejercicio2)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainEjercicio2)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnLeerMas = findViewById<Button>(R.id.btnLeerMas)
        val btnVolver = findViewById<Button>(R.id.btnVolverEj2)

        btnLeerMas.setOnClickListener {
            Toast.makeText(this, "Abriendo la noticia completa...", Toast.LENGTH_SHORT).show()
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}