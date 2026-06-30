package com.example.tareasplus_vladimir_makhonin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditTarea : AppCompatActivity() {


    private val PREFS_NAME = "prefs"
    private val FONT_SIZE_KEY = "font_size"

    private lateinit var btnActualizar: Button
    private lateinit var btnBorrar: Button
    private lateinit var etNombre: EditText
    private lateinit var etFecha: EditText
    private lateinit var etDescripcion: EditText
    private lateinit var db: DatabaseHelper

    private var tareaId: Int = -1


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.edit_tarea)
        db = DatabaseHelper(this)

        etNombre = findViewById(R.id.act4_et_nombreTarea)
        etFecha = findViewById(R.id.act4_et_fechaTarea)
        etDescripcion = findViewById(R.id.act4_et_desTarea)

        btnActualizar = findViewById(R.id.act4_btn_guardar)
        btnBorrar = findViewById(R.id.act4_btn_borrar)

        tareaId = intent.getIntExtra("tarea_id", -1)
        if(tareaId == -1){

            finish()
            return
        }

        val tarea = db.encontrarTarea(tareaId)

        etNombre.setText(tarea.nombre)
        etFecha.setText(tarea.fecha)
        etDescripcion.setText(tarea.descripcion)


        btnActualizar.setOnClickListener{

            addTarea(tareaId)

            //limpiamos los campos y volvemos a MainActivity
            clearEditTexts()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        btnBorrar.setOnClickListener{
            clearEditTexts()
        }

    }

    private fun addTarea(tareaId: Int){

        //Obtenemos lo escrito en los EditText
        val tareaId = tareaId
        val nombre = etNombre.text.toString()
        val fecha = etFecha.text.toString()
        val descripcion = etDescripcion.text.toString()

        val completada = 0

        if (nombre.isNotEmpty() && fecha.isNotEmpty()){

            //creamos objeto tarea y lo ACTUALIZAMOS en la base de datos
            val tarea = Tarea(tareaId, nombre, fecha, descripcion, completada)
            val status = db.actualizarTarea(tarea)


            Toast.makeText(this, "Tarea actualizada", Toast.LENGTH_LONG).show()
            // Limpia los campos de texto.
            clearEditTexts()

        } else {
            Toast.makeText(applicationContext, "Nombre y fecha son requeridos", Toast.LENGTH_LONG).show()

        }
    }

    private fun clearEditTexts() {
        etNombre.text.clear()
        etFecha.text.clear()
        etDescripcion.text.clear()
    }

}