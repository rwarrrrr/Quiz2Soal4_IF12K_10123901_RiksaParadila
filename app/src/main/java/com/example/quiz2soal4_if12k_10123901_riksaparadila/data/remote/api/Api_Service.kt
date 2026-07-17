package com.example.quiz2soal4_if12k_10123901_riksaparadila.data.remote.api

import com.example.quiz2soal4_if12k_10123901_riksaparadila.data.remote.dto.Response_Karakter_Dto
import retrofit2.http.GET

/**
 * Interface Retrofit untuk mendefinisikan endpoint API.
 */
interface Api_Service {
    @GET("character")
    suspend fun ambil_karakter(): Response_Karakter_Dto
}
