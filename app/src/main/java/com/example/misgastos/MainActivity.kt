package com.example.misgastos

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //Aqui se enlaza la respectiva vista de la pantalla
        setContentView(R.layout.activity_main)

        //Al oprimir el botón Comenzar, nos lleva a la pantalla de registro
        findViewById<Button>(R.id.btnComenzar).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        findViewById<Button>(R.id.btnSalir1).setOnClickListener { exitApp() }
    }

    private fun exitApp() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            finishAndRemoveTask()
        } else {
            finishAffinity()
        }
    }
}
