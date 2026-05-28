package com.kelompok2.infomatakuliah.util

import android.content.Context
import android.graphics.Color
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.widget.TextView
import android.widget.Toast
import com.google.gson.JsonSyntaxException
import java.io.IOException

object ErrorHandler {

    fun isOnline(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    fun showToastError(context: Context, message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    fun updateStatus(tvStatus: TextView, message: String, isOnline: Boolean) {
        tvStatus.text = message
        tvStatus.setTextColor(
            if (isOnline)
                Color.parseColor("#2E7D32")
            else
                Color.parseColor("#C62828")
        )
    }

    fun handleException(e: Exception): String {
        return when (e) {
            is IOException -> "Gagal membaca data."
            is JsonSyntaxException -> "Format data tidak valid."
            else -> "Terjadi kesalahan: ${e.message}"
        }
    }
}