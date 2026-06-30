package com.example.tareasplus_vladimir_makhonin

// Importación de las bibliotecas necesarias para la actividad.
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Context
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {


    // Variable para el botón flotante que permite volver a la MainActivity
    private lateinit var button: FloatingActionButton
    // Variables para la barra de herramientas, el ayudante de base de datos y el adaptador de tareas
    private lateinit var toolbar: Toolbar
    private lateinit var db: DatabaseHelper
    private lateinit var tareasAdapter: TareasAdapter
    private lateinit var rv: RecyclerView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Asigna el botón flotante desde el archivo de diseño
        button = findViewById(R.id.act1_btn_addTarea)

        // Configuración de la barra de herramientas
        toolbar = findViewById(R.id.toolbar)
        toolbar.title = "Tareas"// Título de la barra de herramientas
        setSupportActionBar(toolbar) // Establece la barra de herramientas como la barra de acciones de la actividad


        // Configura el botón para ir a AddActivity cuando se hace click
        button.setOnClickListener {
            val intent = Intent(this, AddTarea::class.java) // Crea un Intent para MainActivity
            startActivity(intent) // Inicia MainActivity
        }
       /*  Código comentado que configura los fragmentos para la actividad principal
           supportFragmentManager.beginTransaction()
                .replace(R.id.act1_fragmentView_1, PrimerFragment())
                .commit()
           supportFragmentManager.beginTransaction()
                .replace(R.id.act1_fragmentView_2, SegundoFragment())
                .commit()  */

    }

    // Crea el menú de opciones en la barra de herramientas
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.menu_opciones, menu) // Infla el menú de opciones desde el archivo XML
        return true
    }


    // Maneja la selección de elementos del menú de opciones
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Maneja la selección del elemento
        return when (item.itemId) {
            R.id.action_new_tarea -> { // Cuando se selecciona "Nueva tarea"
                val intent = Intent(this, AddTarea::class.java) // Inicia la actividad para agregar una tarea
                startActivity(intent)
                true
            }
            R.id.action_lista -> { // Cuando se selecciona "Lista de tareas completadas"
                val intent2 = Intent(this, TareasHechas::class.java) // Inicia la actividad para tareas completadas
                startActivity(intent2)
                true
            }
            R.id.action_fuente -> { // Cuando se selecciona "Cambiar fuente"
                // Implementación pendiente
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // Crea un menú contextual
    override fun onCreateContextMenu(menu: ContextMenu, v: View, menuInfo: ContextMenu.ContextMenuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo)
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.context_menu, menu) // Infla el menú contextual desde el archivo XML
    }

    // Maneja la selección de elementos del menú contextual
    override fun onContextItemSelected(item: MenuItem): Boolean {
        val info = item.menuInfo as AdapterView.AdapterContextMenuInfo // Obtiene información del menú contextual
        return when (item.itemId) {
            R.id.cmEnviar -> { // Cuando se selecciona "Enviar"
                // Implementación pendiente
                true
            }
            R.id.cmBorrar -> { // Cuando se selecciona "Borrar"
                // Implementación pendiente
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }

    // Método para visualizar las tareas en el RecyclerView
    private fun viewTareas() {
        // Obtiene la lista de tareas de la base de datos
        val tareasList = db.getAllTareas()
        // Crea un adaptador para el RecyclerView y lo configura
        val adapter = TareasAdapter(tareasList, this)
        rv.layoutManager = LinearLayoutManager(this) // Configura el diseño del RecyclerView como una lista lineal
        rv.adapter = adapter // Establece el adaptador para el RecyclerView
    }
}
