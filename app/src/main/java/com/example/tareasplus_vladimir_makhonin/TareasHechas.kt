package com.example.tareasplus_vladimir_makhonin

// Importación de las bibliotecas necesarias para la actividad.
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TareasHechas : AppCompatActivity() {

    // Variable para el botón flotante que permite volver a la MainActivity
    private lateinit var button: FloatingActionButton
    // Instancia de la clase DatabaseHelper para manejar las operaciones de la base de datos
    private lateinit var db: DatabaseHelper
    // Adaptador para manejar y mostrar las tareas completadas en el RecyclerView
    private lateinit var tareasAdapter: TareasAdapter
    // RecyclerView para mostrar la lista de tareas completadas
    private lateinit var rv: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tareas_hechas)

        // Asigna el botón flotante desde el archivo de diseño
        button = findViewById(R.id.act3_btn_volver)

        // Inicializa el ayudante de base de datos
        db = DatabaseHelper(this)

        // Crea el adaptador usando la lista de tareas completadas de la base de datos
        tareasAdapter = TareasAdapter(db.getAllTareasDone(), this)
        // Asigna el RecyclerView desde el archivo de diseño
        rv = findViewById(R.id.tareasDoneRV)

        // Llama al método para mostrar las tareas completadas
        viewTareas()

        // Configura el botón para volver a MainActivity cuando se hace clic
        button.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java) // Crea un Intent para MainActivity
            startActivity(intent) // Inicia MainActivity
        }
    }

    private fun viewTareas() {
        // Obtiene la lista de tareas COMPLETADAS de la base de datos.
        val tareasList = db.getAllTareasDone()
        // Crea un adaptador para el RecyclerView y lo configura.
        val adapter = TareasAdapter(tareasList, this)
        rv.layoutManager = LinearLayoutManager(this) // Establece el diseño del RecyclerView como una lista lineal
        rv.adapter = adapter // Asigna el adaptador al RecyclerView
    }
}
