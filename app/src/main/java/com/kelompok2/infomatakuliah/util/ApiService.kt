package com.kelompok2.infomatakuliah.util

import com.kelompok2.infomatakuliah.model.MataKuliah
import retrofit2.http.GET

interface ApiService {

    @GET("matakuliah")
    suspend fun getMataKuliah(): List<MataKuliah>
}