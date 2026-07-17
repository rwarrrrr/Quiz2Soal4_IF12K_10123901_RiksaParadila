package com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.repository

import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.model.Karakter

/**
 * Interface Repository untuk Karakter.
 */
interface Repository_Karakter {
    suspend fun ambil_daftar_karakter(): List<Karakter>
}
