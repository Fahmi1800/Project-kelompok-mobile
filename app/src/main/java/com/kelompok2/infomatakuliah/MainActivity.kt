package com.kelompok2.infomatakuliah

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.kelompok2.infomatakuliah.adapter.MataKuliahAdapter
import com.kelompok2.infomatakuliah.util.CacheManager
import com.kelompok2.infomatakuliah.util.DataLoader
import com.kelompok2.infomatakuliah.util.ErrorHandler

class MainActivity : AppCompatActivity() {

    private lateinit var rvMataKuliah : RecyclerView
    private lateinit var tvStatus     : TextView
    private lateinit var btnAmbilData : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvMataKuliah = findViewById(R.id.rvMataKuliah)
        tvStatus     = findViewById(R.id.tvStatus)
        btnAmbilData = findViewById(R.id.btnAmbilData)

        rvMataKuliah.layoutManager = LinearLayoutManager(this)

        btnAmbilData.setOnClickListener {
            ambilData()
        }

        // Otomatis load saat pertama buka
        ambilData()
    }

    private fun ambilData() {
        if (ErrorHandler.isOnline(this)) {
            // Mode Online: baca dari JSON lokal
            try {
                val data = DataLoader.loadFromAssets(this)

                // Simpan ke cache
                CacheManager.saveCache(this, data)

                // Tampilkan di RecyclerView
                rvMataKuliah.adapter = MataKuliahAdapter(this, data)

                // Update status
                ErrorHandler.updateStatus(tvStatus, "Online - Data berhasil dimuat", true)

            } catch (e: Exception) {
                val pesanError = ErrorHandler.handleException(e)
                ErrorHandler.showToastError(this, pesanError)
                ErrorHandler.updateStatus(tvStatus, "Error: $pesanError", false)
            }

        } else {
            // Mode Offline: tampilkan cache
            val cache = CacheManager.loadCache(this)

            if (cache != null) {
                rvMataKuliah.adapter = MataKuliahAdapter(this, cache)
                ErrorHandler.updateStatus(tvStatus, "Offline - Menampilkan data cache", false)
                ErrorHandler.showToastError(this, "Offline Mode - Data dari cache")
            } else {
                ErrorHandler.updateStatus(tvStatus, "Offline - Tidak ada data cache", false)
                ErrorHandler.showToastError(this, "Tidak ada internet dan cache kosong")
            }
        }
    }
}