package com.example.myapplication3

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource

/**
 * GpsActivity: Obtiene la latitud y longitud actual del dispositivo
 * utilizando Google Play Services Location (FusedLocationProviderClient)
 * y solicitando los permisos ACCESS_FINE_LOCATION y ACCESS_COARSE_LOCATION.
 */
class GpsActivity : AppCompatActivity() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var tvGpsInfo: TextView
    private lateinit var btnObtenerGps: Button
    private lateinit var btnVolverGps: Button

    // Launcher para solicitar los permisos ACCESS_FINE_LOCATION y ACCESS_COARSE_LOCATION conjuntamente
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val fineGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        val coarseGranted = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false

        if (fineGranted || coarseGranted) {
            fetchCurrentLocation(fineGranted)
        } else {
            tvGpsInfo.text = "Permiso de ubicación denegado"
            Toast.makeText(this, "Permiso de ubicación denegado", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_gps)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainGps)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvGpsInfo = findViewById(R.id.tvGpsInfo)
        btnObtenerGps = findViewById(R.id.btnObtenerGps)
        btnVolverGps = findViewById(R.id.btnVolverGps)

        // Inicializamos FusedLocationProviderClient
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        btnObtenerGps.setOnClickListener {
            checkPermissionsAndGetLocation()
        }

        btnVolverGps.setOnClickListener {
            finish()
        }
    }

    private fun checkPermissionsAndGetLocation() {
        val finePermission = ContextCompat.checkSelfPermission(
            this, Manifest.permission.ACCESS_FINE_LOCATION
        )
        val coarsePermission = ContextCompat.checkSelfPermission(
            this, Manifest.permission.ACCESS_COARSE_LOCATION
        )

        val hasFine = finePermission == PackageManager.PERMISSION_GRANTED
        val hasCoarse = coarsePermission == PackageManager.PERMISSION_GRANTED

        if (hasFine || hasCoarse) {
            fetchCurrentLocation(hasFine)
        } else {
            // Solicitar permisos conjuntamente en Android 12+
            requestPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    private fun fetchCurrentLocation(isFineLocation: Boolean) {
        val finePermission = ContextCompat.checkSelfPermission(
            this, Manifest.permission.ACCESS_FINE_LOCATION
        )
        val coarsePermission = ContextCompat.checkSelfPermission(
            this, Manifest.permission.ACCESS_COARSE_LOCATION
        )

        if (finePermission != PackageManager.PERMISSION_GRANTED &&
            coarsePermission != PackageManager.PERMISSION_GRANTED
        ) {
            tvGpsInfo.text = "Permisos de ubicación no otorgados"
            return
        }

        // Determinar prioridad según el permiso otorgado
        val priority = if (isFineLocation) {
            Priority.PRIORITY_HIGH_ACCURACY
        } else {
            Priority.PRIORITY_BALANCED_POWER_ACCURACY
        }

        tvGpsInfo.text = "Obteniendo ubicación actual..."

        val cancellationTokenSource = CancellationTokenSource()
        fusedLocationClient.getCurrentLocation(priority, cancellationTokenSource.token)
            .addOnSuccessListener { location ->
                if (location != null) {
                    val info = "Latitud: ${location.latitude}\nLongitud: ${location.longitude}"
                    tvGpsInfo.text = info
                    Toast.makeText(this, "Ubicación obtenida con éxito", Toast.LENGTH_SHORT).show()

                    // Devuelve las coordenadas a la Activity invocadora (RegistroMedidorActivity)
                    val resultIntent = intent.apply {
                        putExtra("latitud", location.latitude)
                        putExtra("longitud", location.longitude)
                    }
                    setResult(RESULT_OK, resultIntent)
                } else {
                    tvGpsInfo.text = "No se pudo obtener la ubicación.\nVerifica que el GPS esté activado."
                    Toast.makeText(this, "Ubicación nula. Activa el GPS.", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener { exception ->
                tvGpsInfo.text = "Error al obtener ubicación: ${exception.localizedMessage}"
                Toast.makeText(this, "Error de localización", Toast.LENGTH_SHORT).show()
            }
    }
}