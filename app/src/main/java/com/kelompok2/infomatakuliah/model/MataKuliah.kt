package com.kelompok2.infomatakuliah.model

import com.google.gson.annotations.SerializedName

data class MataKuliah(
    @SerializedName("id")
    val id: String,

    @SerializedName("nama")
    val nama: String,

    @SerializedName("informasi")
    val informasi: String,

    @SerializedName("kontak")
    val kontak: String
)