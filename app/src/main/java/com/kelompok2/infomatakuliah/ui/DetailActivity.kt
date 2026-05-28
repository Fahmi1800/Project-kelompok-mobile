package com.kelompok2.infomatakuliah.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.kelompok2.infomatakuliah.R

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Ambil data dari Intent
        val nama      = intent.getStringExtra("NAMA")      ?: "-"
        val informasi = intent.getStringExtra("INFORMASI") ?: "-"
        val kontak    = intent.getStringExtra("KONTAK")    ?: "-"

        // Tampilkan ke view
        findViewById<TextView>(R.id.tvDetailNama).text      = nama
        findViewById<TextView>(R.id.tvDetailInformasi).text = informasi
        findViewById<TextView>(R.id.tvDetailKontak).text    = kontak

        // Tombol back di action bar
        supportActionBar?.apply {
            title = "Detail Mata Kuliah"
            setDisplayHomeAsUpEnabled(true)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}