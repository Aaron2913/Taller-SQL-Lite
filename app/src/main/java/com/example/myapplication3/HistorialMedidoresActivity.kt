package com.example.myapplication3

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText

/**
 * HistorialMedidoresActivity: Pantalla de consulta e historial de medidores
 * ordenados por fecha e ID descendente, con buscador en tiempo real por código.
 */
class HistorialMedidoresActivity : AppCompatActivity() {

    private lateinit var etBuscarCodigo: TextInputEditText
    private lateinit var rvMedidores: RecyclerView
    private lateinit var tvEmptyState: TextView
    private lateinit var btnVolverRegistro: Button

    private lateinit var dbHelper: DBHelper
    private lateinit var adapter: MedidorAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_historial_medidores)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainHistorialMedidores)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dbHelper = DBHelper(this)

        etBuscarCodigo = findViewById(R.id.etBuscarCodigo)
        rvMedidores = findViewById(R.id.rvMedidores)
        tvEmptyState = findViewById(R.id.tvEmptyState)
        btnVolverRegistro = findViewById(R.id.btnVolverRegistro)

        // Configuración de RecyclerView
        adapter = MedidorAdapter(emptyList())
        rvMedidores.layoutManager = LinearLayoutManager(this)
        rvMedidores.adapter = adapter

        // Buscador en tiempo real por código
        etBuscarCodigo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                cargarHistorial(s.toString().trim())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnVolverRegistro.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresca la lista automáticamente al regresar de guardar un nuevo registro
        val busquedaActual = etBuscarCodigo.text.toString().trim()
        cargarHistorial(busquedaActual)
    }

    /**
     * Carga todos los registros o los filtra por código según el texto ingresado.
     */
    private fun cargarHistorial(codigo: String = "") {
        val lista = if (codigo.isEmpty()) {
            dbHelper.obtenerTodos()
        } else {
            dbHelper.buscarPorCodigo(codigo)
        }

        adapter.updateData(lista)

        if (lista.isEmpty()) {
            tvEmptyState.visibility = View.VISIBLE
            if (codigo.isEmpty()) {
                tvEmptyState.text = "No hay registros"
            } else {
                tvEmptyState.text = "No se encontraron registros para ese código"
            }
        } else {
            tvEmptyState.visibility = View.GONE
        }
    }
}