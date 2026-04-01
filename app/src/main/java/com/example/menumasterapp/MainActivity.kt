package com.example.menumasterapp

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Habilita el diseño de pantalla completa
        enableEdgeToEdge()

        // 2. Vincula el archivo XML
        setContentView(R.layout.activity_register)

        // 3. Busca el ID 'main' que pusiste en el ScrollView del XML
        val mainView = findViewById<View>(R.id.main)

        // 4. Aplica los márgenes automáticos de la barra de estado/navegación
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}
