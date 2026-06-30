package com.example.tareasplus_vladimir_makhonin


import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Context
import android.view.ContextMenu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.AdapterView

// Fragmento que muestra la lista de tareas pendientes
class PrimerFragment : Fragment() {

    // Instancia de DatabaseHelper para manejar las operaciones de la base de datos
    private lateinit var db: DatabaseHelper
    // Adaptador para el RecyclerView que muestra las tareas
    private lateinit var tareasAdapter: TareasAdapter
    // RecyclerView para mostrar la lista de tareas
    private lateinit var rv: RecyclerView

    // Se ejecuta cuando el fragmento se crea
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            // Aquí se podría inicializar la base de datos o manejar los argumentos si es necesario
            // db = DatabaseHelper(MainActivity)
        }
    }

    // Infla el diseño del fragmento
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Infla el diseño del fragmento y lo devuelve
        return inflater.inflate(R.layout.fragment_primer, container, false)
    }

    // Se ejecuta cuando la vista del fragmento ha sido creada
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        rv = view.findViewById(R.id.tareasRV) // Se asigna el RecyclerView desde el diseño
        db = DatabaseHelper(requireContext()) // Se inicializa la base de datos con el contexto del fragmento

        /* Configura el RecyclerView con un LinearLayoutManager y un adaptador
        rv.layoutManager = LinearLayoutManager(context)
        tareasAdapter = TareasAdapter(db.getAllTareas(), requireContext())
        rv.adapter = tareasAdapter
        */

        viewTareas() // Llama al método para mostrar las tareas
    }

    // Método que configura y muestra la lista de tareas en el RecyclerView
    private fun viewTareas() {
        // Obtiene la lista de tareas de la base de datos
        val tareasList = db.getAllTareas()
        // Crea un adaptador para el RecyclerView y lo configura
        val adapter = TareasAdapter(tareasList, requireContext())
        rv.layoutManager = LinearLayoutManager(context) // Configura el diseño del RecyclerView como una lista lineal
        rv.adapter = adapter // Asigna el adaptador al RecyclerView
    }

    companion object {
        /**
         * Método de fábrica para crear una nueva instancia del fragmento
         * usando los parámetros proporcionados.
         *
         * @param param1 Parámetro 1.
         * @param param2 Parámetro 2.
         * @return Una nueva instancia de PrimerFragment.
         */
        // TODO: Renombrar y cambiar los tipos y número de parámetros según sea necesario
        // @JvmStatic
        /*fun newInstance(param1: String, param2: String) =
            PrimerFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }*/
    }
}