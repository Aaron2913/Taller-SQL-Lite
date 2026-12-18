package com.example.myapplication3

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Ejercicio 3: Pantalla de Login utilizando ConstraintLayout con Guideline vertical al 50%.
 */
class Ejercicio3Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ejercicio3)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainEjercicio3)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val cbRemember = findViewById<CheckBox>(R.id.cbRemember)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)
        val btnCancelar = findViewById<Button>(R.id.btnCancelar)
        val btnVolver = findViewById<Button>(R.id.btnVolverEj3)

        btnIngresar.setOnClickListener {
            val email = etEmail.text.toString()
            val pass = etPassword.text.toString()
            if (email.isNotEmpty() && pass.isNotEmpty()) {
                Toast.makeText(this, "Bienvenido: $email (Recordar: ${cbRemember.isChecked})", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Por favor, ingresa tu correo y contraseña", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancelar.setOnClickListener {
            etEmail.text.clear()
            etPassword.text.clear()
            cbRemember.isChecked = false
            Toast.makeText(this, "Campos limpiados", Toast.LENGTH_SHORT).show()
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}