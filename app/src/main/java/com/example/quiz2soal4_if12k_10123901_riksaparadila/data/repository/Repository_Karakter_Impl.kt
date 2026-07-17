package com.example.quiz2soal4_if12k_10123901_riksaparadila.data.repository

import com.example.quiz2soal4_if12k_10123901_riksaparadila.data.mapper.ke_domain
import com.example.quiz2soal4_if12k_10123901_riksaparadila.data.remote.api.Api_Service
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.model.Karakter
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.repository.Repository_Karakter

/**
 * Implementasi dari Repository_Karakter.
 */
class Repository_Karakter_Impl(
    private val api_service: Api_Service
) : Repository_Karakter {

    override suspend fun ambil_daftar_karakter(): List<Karakter> {
        val hasil_response = api_service.ambil_karakter()
        return hasil_response.daftar_hasil.map { it.ke_domain() }
    }
}
