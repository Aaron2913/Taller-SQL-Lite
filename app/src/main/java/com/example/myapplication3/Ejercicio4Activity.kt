package com.example.myapplication3

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Ejercicio 4: Pantalla con ejemplos de FrameLayout (Notificaciones con Badge y Banner).
 */
class Ejercicio4Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ejercicio4)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainEjercicio4)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnVolver = findViewById<Button>(R.id.btnVolverEj4)

        btnVolver.setOnClickListener {
            finish()
        }
    }
}