package com.example.quiz2soal4_if12k_10123901_riksaparadila.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object untuk response utama dari API Rick and Morty.
 */
data class Response_Karakter_Dto(
    @SerializedName("results")
    val daftar_hasil: List<Karakter_Dto>
)

/**
 * Data Transfer Object untuk detail karakter.
 */
data class Karakter_Dto(
    @SerializedName("id")
    val id_karakter: Int,
    @SerializedName("name")
    val nama_karakter: String,
    @SerializedName("status")
    val status_karakter: String,
    @SerializedName("species")
    val spesies_karakter: String,
    @SerializedName("gender")
    val gender_karakter: String,
    @SerializedName("origin")
    val asal_karakter: Lokasi_Dto,
    @SerializedName("location")
    val lokasi_karakter: Lokasi_Dto,
    @SerializedName("image")
    val gambar_karakter: String,
    @SerializedName("episode")
    val daftar_episode: List<String>
)

data class Lokasi_Dto(
    @SerializedName("name")
    val nama: String,
    @SerializedName("url")
    val url: String
)
