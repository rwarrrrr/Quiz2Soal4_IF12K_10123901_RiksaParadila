package com.example.quiz2soal4_if12k_10123901_riksaparadila.data.remote.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Objek Singleton untuk menyediakan instance Retrofit.
 */
object Retrofit_Client {
    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    val api_service: Api_Service by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(Api_Service::class.java)
    }
}
