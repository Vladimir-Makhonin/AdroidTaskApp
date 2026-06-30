package com.example.tareasplus_vladimir_makhonin

import android.content.ClipDescription
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.content.Intent

// Fragmento que muestra los detalles de una tarea seleccionada
class SegundoFragment : Fragment() {

    // Instancia de DatabaseHelper para acceder a la base de datos
    private lateinit var db: DatabaseHelper
    // TextView para mostrar la fecha de la tarea
    private lateinit var tvFecha: TextView
    // TextView para mostrar la descripción de la tarea
    private lateinit var tvDescription: TextView
    // Variable para almacenar el ID de la tarea seleccionada
    private var tareaId: Int = -1

    companion object {
        // Sección reservada para métodos y variables compartidas (vacía en este caso)
    }

    // Variable que puede contener una tarea, inicializada como null
    private var tarea: Tarea? = null

    // Se ejecuta cuando el fragmento se crea
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {

        }
    }

    // Infla el diseño del fragmento
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Infla el diseño del fragmento y lo devuelve
        return inflater.inflate(R.layout.fragment_segundo, container, false)
    }

    // Se ejecuta después de que la vista ha sido creada
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializa la base de datos con el contexto del fragmento
        db = DatabaseHelper(requireContext())
        // Asigna las vistas del diseño a las variables
        tvFecha = view.findViewById(R.id.segfrag_tvFecha)
        tvDescription = view.findViewById(R.id.segfrag_tvDescripcion)
    }
}
