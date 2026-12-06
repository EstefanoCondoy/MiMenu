package com.example.mimenu

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class InformacionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        findViewById<TextView>(R.id.titulo_detalle).setText(R.string.informacion)
        findViewById<TextView>(R.id.descripcion_detalle).setText(R.string.detalle_informacion)
    }
}
