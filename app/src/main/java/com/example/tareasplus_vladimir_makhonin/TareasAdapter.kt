package com.example.tareasplus_vladimir_makhonin

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.text.Html
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView

// Adaptador para el RecyclerView que muestra la lista de tareas
class TareasAdapter(private var tareasLista: List<Tarea>, context: Context) : RecyclerView.Adapter<TareasAdapter.TareaViewHolder>() {

    // Instancia de DatabaseHelper para gestionar las tareas en la base de datos
    private val db: DatabaseHelper = DatabaseHelper(context)

    // Clase ViewHolder que contiene las vistas para cada elemento de la lista
    class TareaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        // Referencia a la actividad actual del contexto
        private val mActivity = itemView.context as Activity

        // Método para enviar un correo electrónico con el asunto y el cuerpo en formato HTML
        fun sendEmailSingleRecipient(subject: String?, htmlBody: String?) {
            val emailIntent = Intent(Intent.ACTION_SEND)
            emailIntent.data = Uri.parse("mailto:")
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject)
            // Adding HTML body
            emailIntent.putExtra(Intent.EXTRA_TEXT, Html.fromHtml(htmlBody))
            emailIntent.type = "text/html"
            mActivity.startActivity(emailIntent)
        }

        // Vistas en el diseño del elemento de la tarea
        val btnMandar: ImageView = itemView.findViewById(R.id.act1_btn_mandar) // Botón para enviar tarea por correo
        val nombreTextView: TextView = itemView.findViewById(R.id.act1_tv_nombre) // Nombre de la tarea
        val btnBorrar: ImageView = itemView.findViewById(R.id.act1_btn_borrar) // Botón para borrar tarea
        val btnCompletar: ImageView = itemView.findViewById(R.id.act1_btn_completar) // Botón para marcar tarea como completada
    }

    // Crea y devuelve un nuevo ViewHolder inflando el diseño del elemento de la tarea
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TareaViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.tarea_item, parent, false)
        return TareaViewHolder(itemView)
    }

    // Devuelve el número de elementos en la lista de tareas
    override fun getItemCount(): Int = tareasLista.size

    // Vincula los datos de una tarea a las vistas en el ViewHolder
    override fun onBindViewHolder(holder: TareaViewHolder, position: Int) {
        val tarea = tareasLista[position]
        holder.nombreTextView.text = tarea.nombre // Muestra el nombre de la tarea

        // Botón para borrar la tarea
        holder.btnBorrar.setOnClickListener {
            db.delTarea(tarea) // Elimina la tarea de la base de datos
            refrescar(db.getAllTareas()) // Refresca la lista de tareas
        }

        // Botón para completar la tarea
        holder.btnCompletar.setOnClickListener {
            db.compTarea(tarea) // Marca la tarea como completada
            refrescar(db.getAllTareas()) // Refresca la lista de tareas
        }

        // Botón para enviar la fecha y descripción de la tarea por correo electrónico
        holder.btnMandar.setOnClickListener {
            holder.sendEmailSingleRecipient(tarea.nombre, "Fecha: " + tarea.fecha + "\r\n Descripción: " + tarea.descripcion)
        }

        // Pulsación corta para mostrar los detalles de la tarea en el SegundoFragment
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, SegundoFragment::class.java).apply {
                putExtra("tarea_id", tarea.id) // Pasa el ID de la tarea
            }
            holder.itemView.context.startActivity(intent)
        }

        // Pulsación larga para abrir la actividad EditTarea
        holder.itemView.setOnLongClickListener {
            val intent = Intent(holder.itemView.context, EditTarea::class.java).apply {
                putExtra("tarea_id", tarea.id) // Pasa el ID de la tarea
            }
            holder.itemView.context.startActivity(intent)
            true
        }
    }

    // Método para refrescar la lista de tareas con una nueva lista y notificar al adaptador
    fun refrescar(NewTareas: List<Tarea>) {
        tareasLista = NewTareas
        notifyDataSetChanged() // Notifica al adaptador que los datos han cambiado
    }
}
