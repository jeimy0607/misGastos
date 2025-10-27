package com.example.misgastos

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //Aqui se enlaza la respectiva vista de la pantalla
        setContentView(R.layout.activity_register)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etPresupuesto = findViewById<EditText>(R.id.etPresupuesto)
        val rgModo = findViewById<RadioGroup>(R.id.rgModo)
        val cbAlertas = findViewById<CheckBox>(R.id.cbAlertas)

        //Recibe todos los valores del usuario
        findViewById<Button>(R.id.btnEnviar).setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val presupuestoTxt = etPresupuesto.text.toString().trim()
            val modo = if (rgModo.checkedRadioButtonId == R.id.rbAvanzado) "Avanzado" else "Básico"
            val alertas = cbAlertas.isChecked

            //Valida que esten correctos los datos
            if (nombre.isEmpty() || presupuestoTxt.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val presupuesto = presupuestoTxt.toDoubleOrNull()
            if (presupuesto == null || presupuesto <= 0.0) {
                Toast.makeText(this, "Ingresa un presupuesto válido (> 0)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //Pasa a la pantalla de confirmación pasandole en el INTENT toda la información recibida
            val intent = Intent(this, ConfirmActivity::class.java).apply {
                putExtra("nombre", nombre)
                putExtra("presupuesto", presupuesto)
                putExtra("modo", modo)
                putExtra("alertas", alertas)
            }
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnSalir2).setOnClickListener { exitApp() }
    }

    private fun exitApp() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            finishAndRemoveTask()
        } else {
            finishAffinity()
        }
    }
}
