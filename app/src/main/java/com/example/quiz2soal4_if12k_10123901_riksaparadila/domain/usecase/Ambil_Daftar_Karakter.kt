package com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.usecase

import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.model.Karakter
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.repository.Repository_Karakter

/**
 * Use Case untuk mengambil daftar karakter dari repository.
 */
class Ambil_Daftar_Karakter(
    private val repository: Repository_Karakter
) {
    suspend fun eksekusi(): List<Karakter> {
        return repository.ambil_daftar_karakter()
    }
}
