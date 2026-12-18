package com.example.myapplication3

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Ejercicio 1: Tarjeta de Perfil utilizando LinearLayout.
 * Muestra el perfil de usuario con una distribución de botones basada en layout_weight.
 */
class Ejercicio1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ejercicio1)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainEjercicio1)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnSeguir = findViewById<Button>(R.id.btnSeguir)
        val btnMensaje = findViewById<Button>(R.id.btnMensaje)
        val btnCompartir = findViewById<Button>(R.id.btnCompartir)
        val btnVolver = findViewById<Button>(R.id.btnVolverEj1)

        btnSeguir.setOnClickListener {
            Toast.makeText(this, "Has hecho clic en Seguir", Toast.LENGTH_SHORT).show()
        }

        btnMensaje.setOnClickListener {
            Toast.makeText(this, "Has hecho clic en Mensaje (Botón con peso 2)", Toast.LENGTH_SHORT).show()
        }

        btnCompartir.setOnClickListener {
            Toast.makeText(this, "Has hecho clic en Compartir", Toast.LENGTH_SHORT).show()
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}