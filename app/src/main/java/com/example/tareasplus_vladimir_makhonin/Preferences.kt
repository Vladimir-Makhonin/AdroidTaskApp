package com.example.tareasplus_vladimir_makhonin

import android.content.Context
import android.content.SharedPreferences



class Preferences(context: Context) {

    companion object {

        const val PREFS_NAME = "myDatabase"
        const val IDOMA = ""
        const val FUENTE = ""
    }

    val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, 0)


}