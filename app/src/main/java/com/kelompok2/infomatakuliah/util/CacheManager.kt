package com.kelompok2.infomatakuliah.util

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.kelompok2.infomatakuliah.model.MataKuliah

object CacheManager {

    private const val PREF_NAME = "CACHE_MATAKULIAH"
    private const val KEY_DATA  = "data_matakuliah"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveCache(context: Context, data: List<MataKuliah>) {
        val json = Gson().toJson(data)
        getPrefs(context).edit().putString(KEY_DATA, json).apply()
    }

    fun loadCache(context: Context): List<MataKuliah>? {
        val json = getPrefs(context).getString(KEY_DATA, null) ?: return null
        val type = object : TypeToken<List<MataKuliah>>() {}.type
        return Gson().fromJson(json, type)
    }

    fun isCacheAvailable(context: Context): Boolean {
        return getPrefs(context).contains(KEY_DATA)
    }
}