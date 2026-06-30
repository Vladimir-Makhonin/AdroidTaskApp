package com.example.tareasplus_vladimir_makhonin
// Importación de las bibliotecas necesarias para la actividad.
import android.content.ClipDescription
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class AddTarea : AppCompatActivity() {

    // Variables para los botones y campos de texto de la interfaz de usuario
    private lateinit var btnGuardar: Button
    private lateinit var btnBorrar: Button
    private lateinit var etNombre: EditText
    private lateinit var etFecha: EditText
    private lateinit var etDescripcion: EditText
    private lateinit var db: DatabaseHelper // Instancia de la clase DatabaseHelper para manejar la base de datos

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.add_tarea)

        // Inicializamos las variables con los elementos de la interfaz de usuario
        db = DatabaseHelper(this) // Crea una instancia de DatabaseHelper para manejar la base de datos
        etNombre = findViewById(R.id.act2_et_nombreTarea) // Asigna el campo de texto para el nombre de la tarea
        etFecha = findViewById(R.id.act2_et_fechaTarea) // Asigna el campo de texto para la fecha de la tarea
        etDescripcion = findViewById(R.id.act2_et_desTarea) // Asigna el campo de texto para la descripción de la tarea

        btnGuardar = findViewById(R.id.act2_btn_guardar) // Botón para guardar la tarea
        btnBorrar = findViewById(R.id.act2_btn_borrar) // Botón para borrar los campos de texto

        // Configura el botón "Borrar" para limpiar los campos de texto
        btnBorrar.setOnClickListener {
            clearEditTexts() // Llama al método para limpiar los campos de texto
        }

        // Configura el botón "Guardar" para agregar la tarea y volver a MainActivity
        btnGuardar.setOnClickListener {
            addTarea() // Llama al método para agregar la tarea
            // Crea un Intent para volver a MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent) // Inicia MainActivity
        }
    }

    // Método para agregar una tarea a la base de datos
    private fun addTarea() {
        // Obtiene el texto de los EditText
        val nombre = etNombre.text.toString()
        val fecha = etFecha.text.toString()
        val descripcion = etDescripcion.text.toString()
        val completada = 0 // La tarea se marca como no completada inicialmente

        // Verifica que los campos "nombre" y "fecha" no estén vacíos
        if (nombre.isNotEmpty() && fecha.isNotEmpty()) {
            // Crea un objeto Tarea y lo añade a la base de datos
            val tarea = Tarea(0, nombre, fecha, descripcion, completada)
            val status = db.addTarea(tarea) // Añade la tarea a la base de datos

            if (status > -1) {
                Toast.makeText(this, "Tarea guardada", Toast.LENGTH_LONG).show()
                // Limpia los campos de texto si la tarea se guardó correctamente
                clearEditTexts()
            }
        } else {
            // Muestra un mensaje si los campos "nombre" y "fecha" están vacíos
            Toast.makeText(applicationContext, "Nombre y fecha son requeridos", Toast.LENGTH_LONG).show()
        }
    }

    // Método para limpiar los campos de texto
    private fun clearEditTexts() {
        etNombre.text.clear() // Limpia el campo de texto del nombre
        etFecha.text.clear() // Limpia el campo de texto de la fecha
        etDescripcion.text.clear() // Limpia el campo de texto de la descripción
    }
}

