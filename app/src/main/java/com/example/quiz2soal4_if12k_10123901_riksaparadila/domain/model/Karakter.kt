package com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.model

import java.io.Serializable

/**
 * Model domain untuk Karakter.
 * Digunakan di lapisan domain dan presentasi.
 */
data class Karakter(
    val id_karakter: Int,
    val nama_karakter: String,
    val status_karakter: String,
    val spesies_karakter: String,
    val gender_karakter: String,
    val asal_karakter: String,
    val lokasi_karakter: String,
    val gambar_karakter: String,
    val episode_karakter: List<String>
) : Serializable
