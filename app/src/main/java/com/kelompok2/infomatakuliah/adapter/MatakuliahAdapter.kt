package com.kelompok2.infomatakuliah.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.kelompok2.infomatakuliah.R
import com.kelompok2.infomatakuliah.model.MataKuliah
import com.kelompok2.infomatakuliah.ui.DetailActivity

class MataKuliahAdapter(
    private val context: Context,
    private val listMataKuliah: List<MataKuliah>
) : RecyclerView.Adapter<MataKuliahAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama     : TextView = itemView.findViewById(R.id.tvNama)
        val tvInformasi: TextView = itemView.findViewById(R.id.tvInformasi)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_matakuliah, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mk = listMataKuliah[position]

        holder.tvNama.text      = mk.nama
        holder.tvInformasi.text = mk.informasi

        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra("NAMA",      mk.nama)
                putExtra("INFORMASI", mk.informasi)
                putExtra("KONTAK",    mk.kontak)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listMataKuliah.size
}