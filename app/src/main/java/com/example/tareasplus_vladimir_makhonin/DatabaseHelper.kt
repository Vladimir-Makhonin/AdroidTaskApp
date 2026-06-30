package com.example.tareasplus_vladimir_makhonin

import android.content.ContentUris
import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.widget.Toast
import androidx.core.content.contentValuesOf
import androidx.media3.common.util.Log
import android.content.Context

// Clase para manejar la base de datos de la aplicación
// Hereda de la clase SQLiteOpenHelper
class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        // Nombre de la base de datos
        private const val DATABASE_NAME = "TareasDatabase"
        // Versión de la base de datos
        private const val DATABASE_VERSION = 1
        // Nombre de la tabla donde se almacenarán las tareas
        private const val TABLE_TAREAS = "tareas"
        // Nombres de las columnas de la tabla
        private const val KEY_ID = "id"
        private const val KEY_NOMBRE = "nombre"
        private const val KEY_FECHA = "fecha"
        private const val KEY_DESCRIPCION = "descripcion"
        private const val KEY_COMPLETADA = "completada"
    }

    // Método que se ejecuta al crear la base de datos
    override fun onCreate(db: SQLiteDatabase?) {
        // Define la sentencia SQL para crear la tabla de tareas
        val createTareasTable = "CREATE TABLE $TABLE_TAREAS ($KEY_ID INTEGER PRIMARY KEY, $KEY_NOMBRE TEXT, $KEY_FECHA TEXT, $KEY_DESCRIPCION TEXT, $KEY_COMPLETADA INTEGER)"
        // Ejecuta la sentencia SQL para crear la tabla
        db?.execSQL(createTareasTable)
    }

    // Método que se ejecuta cuando la base de datos necesita ser actualizada
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        // Elimina la tabla existente y la vuelve a crear
        val dropQuery = "DROP TABLE IF EXISTS $TABLE_TAREAS"
        db?.execSQL(dropQuery)
        onCreate(db)
    }

    // Método para agregar una tarea a la base de datos
    fun addTarea(tarea: Tarea): Long {
        try {
            val db = this.writableDatabase
            val valores = ContentValues()
            valores.put(KEY_NOMBRE, tarea.nombre)
            valores.put(KEY_FECHA, tarea.fecha)
            valores.put(KEY_DESCRIPCION, tarea.descripcion)
            valores.put(KEY_COMPLETADA, tarea.completada)
            val exito = db.insert(TABLE_TAREAS, null, valores) // Inserta los valores en la tabla
            db.close() // Cierra la base de datos
            return exito
        } catch (e: Exception) {
            Log.e("Error", "Error al agregar tarea", e) // Manejo de errores
            return -1
        }
    }

    // Método que muestra todas las tareas SIN COMPLETAR
    fun getAllTareas(): List<Tarea> {
        val tareasLista = mutableListOf<Tarea>()
        val db = this.writableDatabase
        val query = "SELECT * FROM $TABLE_TAREAS WHERE $KEY_COMPLETADA = 0"
        val cursor = db.rawQuery(query, null)
        while (cursor.moveToNext()) {
            // Guardamos datos de la base en estas variables
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID))
            val nombre = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NOMBRE))
            val descripcion = cursor.getString(cursor.getColumnIndexOrThrow(KEY_DESCRIPCION))
            val fecha = cursor.getString(cursor.getColumnIndexOrThrow(KEY_FECHA))
            // Creamos un objeto Tarea con los datos extraídos
            val tarea = Tarea(id, nombre, fecha, descripcion, 0)
            tareasLista.add(tarea)
        }
        // Cerramos el cursor, la base de datos y devolvemos la lista de todas las tareas sin completar
        cursor.close()
        db.close()
        return tareasLista
    }

    // Método que muestra todas las tareas COMPLETADAS
    fun getAllTareasDone(): List<Tarea> {
        val tareasDoneLista = mutableListOf<Tarea>()
        val db = this.writableDatabase
        val query = "SELECT * FROM $TABLE_TAREAS WHERE $KEY_COMPLETADA = 1"
        val cursor = db.rawQuery(query, null)
        while (cursor.moveToNext()) {
            // Guardamos datos de la base en estas variables
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID))
            val nombre = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NOMBRE))
            val descripcion = cursor.getString(cursor.getColumnIndexOrThrow(KEY_DESCRIPCION))
            val fecha = cursor.getString(cursor.getColumnIndexOrThrow(KEY_FECHA))
            // Creamos un objeto Tarea con los datos extraídos
            val tarea = Tarea(id, nombre, fecha, descripcion, 1)
            tareasDoneLista.add(tarea)
        }
        // Cerramos el cursor, la base de datos y devolvemos la lista de todas las tareas completadas
        cursor.close()
        db.close()
        return tareasDoneLista
    }

    // Método para borrar una tarea identificada por su ID
    fun delTarea(tarea: Tarea): Int {
        val db = this.writableDatabase
        val success = db.delete(TABLE_TAREAS, "$KEY_ID = ?", arrayOf(tarea.id.toString())) // Borra la tarea
        db.close() // Cierra la base de datos
        return success
    }

    // Método para completar una tarea cambiando el valor de KEY_COMPLETADA a "1"
    fun compTarea(tarea: Tarea) {
        val db = this.writableDatabase
        val valores = ContentValues().apply {
            put(KEY_COMPLETADA, 1) // Marca la tarea como completada
        }
        db.update(TABLE_TAREAS, valores, "$KEY_ID = ?", arrayOf(tarea.id.toString())) // Actualiza la tarea
        db.close() // Cierra la base de datos
    }

    // Método que busca una tarea por su ID
    fun encontrarTarea(tareaID: Int): Tarea {
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_TAREAS WHERE $KEY_ID = $tareaID"
        val cursor = db.rawQuery(query, null)
        cursor.moveToFirst()
        val id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID))
        val nombre = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NOMBRE))
        val descripcion = cursor.getString(cursor.getColumnIndexOrThrow(KEY_DESCRIPCION))
        val fecha = cursor.getString(cursor.getColumnIndexOrThrow(KEY_FECHA))
        val completada = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_COMPLETADA))
        cursor.close() // Cierra el cursor
        db.close() // Cierra la base de datos
        return Tarea(id, nombre, fecha, descripcion, completada) // Devuelve el objeto Tarea
    }

    // Método para actualizar una tarea existente
    fun actualizarTarea(tarea: Tarea) {
        val db = writableDatabase
        val valores = ContentValues().apply {
            put(KEY_NOMBRE, tarea.nombre)
            put(KEY_FECHA, tarea.fecha)
            put(KEY_DESCRIPCION, tarea.descripcion)
            put(KEY_COMPLETADA, tarea.completada)
        }
        db.update(TABLE_TAREAS, valores, "$KEY_ID = ?", arrayOf(tarea.id.toString())) // Actualiza los datos
        db.close() // Cierra la base de datos
    }
}
