package com.kelompok2.infomatakuliah.util

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.kelompok2.infomatakuliah.model.MataKuliah

object DataLoader {

    fun loadFromAssets(context: Context): List<MataKuliah> {
        val jsonString = context.assets
            .open("matakuliah.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<MataKuliah>>() {}.type
        return Gson().fromJson(jsonString, type)
    }
}