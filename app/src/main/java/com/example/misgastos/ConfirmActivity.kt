package com.example.misgastos

//Este import nos trae el contenido de Intent que corresponte a la respuesta del método que contiene
// la clase RegisterActivity luego de oprimir el botón Enviar
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //Aqui se enlaza la respectiva vista de la pantalla
        setContentView(R.layout.activity_confirm)

        //Se obtiene el contenido de Intent y se guardan los valores en variables para luego imprimirlas
        val nombre = intent.getStringExtra("nombre") ?: ""
        val presupuesto = intent.getDoubleExtra("presupuesto", 0.0)
        val modo = intent.getStringExtra("modo") ?: ""
        val alertas = intent.getBooleanExtra("alertas", false)

        //Se imprimen los valores correspondientes con un texto que indica que es cada dato
        findViewById<TextView>(R.id.tvNombre).text = "Nombre: $nombre"
        findViewById<TextView>(R.id.tvPresupuesto).text = "Presupuesto mensual: $%.2f".format(presupuesto)
        findViewById<TextView>(R.id.tvModo).text = "Modo de control: $modo"
        findViewById<TextView>(R.id.tvAlertas).text = "Alertas: " + if (alertas) "Activadas" else "Desactivadas"

        //Se obtiene el elemento de vista encontrado en activity_confirm.xml por medio de su ID
        findViewById<Button>(R.id.btnVolver).setOnClickListener {
            val i = Intent(this, MainActivity::class.java)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(i)
            finish()
        }
        //Se obtiene el elemento de vista encontrado en activity_confirm.xml por medio de su ID
        findViewById<Button>(R.id.btnSalir3).setOnClickListener { exitApp() }
    }

    private fun exitApp() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            finishAndRemoveTask()
        } else {
            finishAffinity()
        }
    }
}
