package com.example.quiz2soal4_if12k_10123901_riksaparadila.data.mapper

import com.example.quiz2soal4_if12k_10123901_riksaparadila.data.remote.dto.Karakter_Dto
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.model.Karakter

/**
 * Fungsi untuk memetakan dari Karakter_Dto ke Karakter (Domain Model).
 */
fun Karakter_Dto.ke_domain(): Karakter {
    return Karakter(
        id_karakter = this.id_karakter,
        nama_karakter = this.nama_karakter,
        status_karakter = this.status_karakter,
        spesies_karakter = this.spesies_karakter,
        gender_karakter = this.gender_karakter,
        asal_karakter = this.asal_karakter.nama,
        lokasi_karakter = this.lokasi_karakter.nama,
        gambar_karakter = this.gambar_karakter,
        episode_karakter = this.daftar_episode
    )
}
