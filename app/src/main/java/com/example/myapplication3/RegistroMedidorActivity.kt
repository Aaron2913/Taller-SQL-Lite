package com.example.myapplication3

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * RegistroMedidorActivity: Formulario para el registro de nuevos medidores en SQLite
 * y autocompletado inteligente del número de medidor según registros anteriores.
 */
class RegistroMedidorActivity : AppCompatActivity() {

    private lateinit var etCodigoMedidor: TextInputEditText
    private lateinit var etNumeroMedidor: TextInputEditText
    private lateinit var etBarrio: TextInputEditText
    private lateinit var etLatitud: TextInputEditText
    private lateinit var etLongitud: TextInputEditText

    private lateinit var btnObtenerUbicacion: Button
    private lateinit var btnGuardar: Button
    private lateinit var btnVerHistorial: Button
    private lateinit var btnVolverMenu: Button

    private lateinit var dbHelper: DBHelper
    private var isNumeroEditadoManualmente = false

    // Launcher para obtener coordenadas de GpsActivity si devuelve resultados
    private val gpsLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK && result.data != null) {
            val lat = result.data?.getDoubleExtra("latitud", 0.0) ?: 0.0
            val lng = result.data?.getDoubleExtra("longitud", 0.0) ?: 0.0
            if (lat != 0.0 || lng != 0.0) {
                actualizarCoordenadas(lat, lng)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro_medidor)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainRegistroMedidor)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dbHelper = DBHelper(this)

        etCodigoMedidor = findViewById(R.id.etCodigoMedidor)
        etNumeroMedidor = findViewById(R.id.etNumeroMedidor)
        etBarrio = findViewById(R.id.etBarrio)
        etLatitud = findViewById(R.id.etLatitud)
        etLongitud = findViewById(R.id.etLongitud)

        btnObtenerUbicacion = findViewById(R.id.btnObtenerUbicacion)
        btnGuardar = findViewById(R.id.btnGuardar)
        btnVerHistorial = findViewById(R.id.btnVerHistorial)
        btnVolverMenu = findViewById(R.id.btnVolverMenu)

        setupAutocompletado()

        btnObtenerUbicacion.setOnClickListener {
            val intent = Intent(this, GpsActivity::class.java)
            gpsLauncher.launch(intent)
        }

        btnGuardar.setOnClickListener {
            guardarRegistro()
        }

        btnVerHistorial.setOnClickListener {
            startActivity(Intent(this, HistorialMedidoresActivity::class.java))
        }

        btnVolverMenu.setOnClickListener {
            finish()
        }
    }

    /**
     * Reutiliza las coordenadas devueltas por el módulo GPS y las coloca en los campos de solo lectura.
     */
    fun actualizarCoordenadas(latitud: Double, longitud: Double) {
        etLatitud.setText(latitud.toString())
        etLongitud.setText(longitud.toString())
    }

    /**
     * Escucha los cambios en el código de medidor y busca el último registro en SQLite para autocompletar el número.
     */
    private fun setupAutocompletado() {
        etNumeroMedidor.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (etNumeroMedidor.hasFocus()) {
                    isNumeroEditadoManualmente = true
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        etCodigoMedidor.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val codigo = s.toString().trim()
                if (codigo.isNotEmpty() && !isNumeroEditadoManualmente) {
                    val ultimo = dbHelper.obtenerUltimoPorCodigo(codigo)
                    if (ultimo != null) {
                        etNumeroMedidor.setText(ultimo.numeroMedidor)
                    }
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    /**
     * Valida los datos e inserta un nuevo registro histórico en la base de datos SQLite.
     */
    private fun guardarRegistro() {
        val codigo = etCodigoMedidor.text.toString().trim()
        val numero = etNumeroMedidor.text.toString().trim()
        val barrio = etBarrio.text.toString().trim()
        val latStr = etLatitud.text.toString().trim()
        val lngStr = etLongitud.text.toString().trim()

        if (codigo.isEmpty()) {
            etCodigoMedidor.error = "Ingresa el código del medidor"
            Toast.makeText(this, "Por favor, completa el código del medidor", Toast.LENGTH_SHORT).show()
            return
        }

        if (numero.isEmpty()) {
            etNumeroMedidor.error = "Ingresa el número de medidor"
            Toast.makeText(this, "Por favor, completa el número de medidor", Toast.LENGTH_SHORT).show()
            return
        }

        if (barrio.isEmpty()) {
            etBarrio.error = "Ingresa el barrio"
            Toast.makeText(this, "Por favor, completa el barrio", Toast.LENGTH_SHORT).show()
            return
        }

        val latitud = latStr.toDoubleOrNull()
        val longitud = lngStr.toDoubleOrNull()

        if (latitud == null || longitud == null) {
            Toast.makeText(this, "Coordenadas GPS no disponibles. Presiona OBTENER COORDENADAS GPS.", Toast.LENGTH_LONG).show()
            return
        }

        // Formato automático de fecha dd/MM/yy (ej. 12/12/26)
        val sdf = SimpleDateFormat("dd/MM/yy", Locale.getDefault())
        val fechaActual = sdf.format(Date())

        val nuevoMedidor = Medidor(
            codigoMedidor = codigo,
            numeroMedidor = numero,
            barrio = barrio,
            latitud = latitud,
            longitud = longitud,
            fecha = fechaActual
        )

        val idInsertado = dbHelper.insertar(nuevoMedidor)
        if (idInsertado != -1L) {
            Toast.makeText(this, "Medidor registrado correctamente", Toast.LENGTH_SHORT).show()
            limpiarFormulario()
        } else {
            Toast.makeText(this, "Error al guardar el registro en la base de datos", Toast.LENGTH_SHORT).show()
        }
    }

    private fun limpiarFormulario() {
        etCodigoMedidor.text?.clear()
        etNumeroMedidor.text?.clear()
        etBarrio.text?.clear()
        etLatitud.text?.clear()
        etLongitud.text?.clear()
        isNumeroEditadoManualmente = false
        etCodigoMedidor.requestFocus()
    }
}