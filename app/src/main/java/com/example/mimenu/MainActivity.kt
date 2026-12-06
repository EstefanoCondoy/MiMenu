package com.example.mimenu

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val contenido: View = findViewById(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(contenido) { vista, insets ->
            val bordes = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            vista.setPadding(bordes.left, bordes.top, bordes.right, bordes.bottom)
            WindowInsetsCompat.CONSUMED
        }

        //CARGAR EL MENU...
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        configurarMenuInferior()
        configurarMenuEmergente()
    }

    private fun configurarMenuInferior() {
        val menuInferior: BottomNavigationView = findViewById(R.id.menu_inferior)
        menuInferior.setOnItemSelectedListener { opcion ->
            when (opcion.itemId) {
                R.id.menu_inicio -> {
                    MaterialAlertDialogBuilder(this)
                        .setTitle(R.string.bienvenida)
                        .setPositiveButton(android.R.string.ok, null)
                        .show()
                    true
                }
                R.id.menu_informacion -> {
                    startActivity(Intent(this, InformacionActivity::class.java))
                    // Inicio sigue seleccionado al volver a esta pantalla.
                    false
                }
                else -> false
            }
        }
    }

    private fun configurarMenuEmergente() {
        val botonMenu: View = findViewById(R.id.boton_menu_emergente)
        botonMenu.setOnClickListener { vista ->
            val menu = PopupMenu(this, vista)
            menu.inflate(R.menu.menu_emergente)
            menu.setOnMenuItemClickListener { opcion ->
                if (opcion.itemId == R.id.menu_ayuda) {
                    startActivity(Intent(this, AyudaActivity::class.java))
                    true
                } else {
                    false
                }
            }
            menu.show()
        }
    }

    //funcion para mostrar el menu...
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    //funcion para que activen los botones...

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.li_perfil -> mostrarMensaje("Perfil")
            R.id.li_cita -> mostrarMensaje("Agendar Cita")
            R.id.li_acerca -> mostrarMensaje("Acerca de")
            R.id.li_alerta -> mostrarMensaje("Alerta")
            R.id.li_salir -> mostrarMensaje("Cerrar Cesion")
        }
        return super.onOptionsItemSelected(item)
    }
    //Funcion que envia mensajes...

    private fun mostrarMensaje(mensaje: String){

        Toast.makeText(this,mensaje,Toast.LENGTH_LONG).show()

    }
}
