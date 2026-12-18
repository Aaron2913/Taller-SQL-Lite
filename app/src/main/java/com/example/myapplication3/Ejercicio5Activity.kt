package com.example.myapplication3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Ejercicio 5: Calculadora utilizando GridLayout.
 * Contiene la lógica completa en Kotlin para operaciones básicas (+, -, ×, ÷), borrado (C) e igual (=).
 */
class Ejercicio5Activity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var currentInput: String = ""
    private var firstOperand: Double? = null
    private var pendingOperation: String? = null
    private var isNewOp: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ejercicio5)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainEjercicio5)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvDisplay = findViewById(R.id.tvDisplay)

        // Asignación de botones numéricos
        val digitButtons = listOf(
            R.id.btn0 to "0", R.id.btn1 to "1", R.id.btn2 to "2",
            R.id.btn3 to "3", R.id.btn4 to "4", R.id.btn5 to "5",
            R.id.btn6 to "6", R.id.btn7 to "7", R.id.btn8 to "8",
            R.id.btn9 to "9"
        )

        for ((id, digit) in digitButtons) {
            findViewById<Button>(id).setOnClickListener {
                onDigitPressed(digit)
            }
        }

        // Asignación de botones de operaciones
        findViewById<Button>(R.id.btnPlus).setOnClickListener { onOperatorPressed("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { onOperatorPressed("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorPressed("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorPressed("÷") }

        // Botón Punto (.)
        findViewById<Button>(R.id.btnDot).setOnClickListener {
            if (isNewOp) {
                currentInput = "0."
                isNewOp = false
            } else if (!currentInput.contains(".")) {
                currentInput += "."
            }
            tvDisplay.text = currentInput
        }

        // Botón Borrar (C)
        findViewById<Button>(R.id.btnC).setOnClickListener {
            clearCalculator()
        }

        // Botón Igual (=)
        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            calculateResult()
        }

        // Botón Volver
        findViewById<Button>(R.id.btnVolverEj5).setOnClickListener {
            finish()
        }
    }

    private fun onDigitPressed(digit: String) {
        if (isNewOp) {
            currentInput = digit
            isNewOp = false
        } else {
            currentInput += digit
        }
        tvDisplay.text = currentInput
    }

    private fun onOperatorPressed(op: String) {
        if (currentInput.isNotEmpty()) {
            firstOperand = currentInput.toDoubleOrNull()
            pendingOperation = op
            isNewOp = true
        }
    }

    private fun calculateResult() {
        val secondOperand = currentInput.toDoubleOrNull()
        val first = firstOperand
        val op = pendingOperation

        if (first != null && secondOperand != null && op != null) {
            val result = when (op) {
                "+" -> first + secondOperand
                "-" -> first - secondOperand
                "×" -> first * secondOperand
                "÷" -> {
                    if (secondOperand == 0.0) {
                        Toast.makeText(this, "Error: División para cero", Toast.LENGTH_SHORT).show()
                        clearCalculator()
                        return
                    } else {
                        first / secondOperand
                    }
                }
                else -> 0.0
            }

            // Formatear resultado para no mostrar decimales innecesarios si es entero
            val formattedResult = if (result % 1.0 == 0.0) {
                result.toLong().toString()
            } else {
                result.toString()
            }

            tvDisplay.text = formattedResult
            currentInput = formattedResult
            firstOperand = result
            pendingOperation = null
            isNewOp = true
        }
    }

    private fun clearCalculator() {
        currentInput = ""
        firstOperand = null
        pendingOperation = null
        isNewOp = true
        tvDisplay.text = "0"
    }
}