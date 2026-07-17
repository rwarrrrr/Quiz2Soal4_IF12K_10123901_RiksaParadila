package com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.home

import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.model.Karakter

/**
 * Sealed class untuk merepresentasikan state dari halaman Home.
 */
sealed class HomeState {
    object Loading : HomeState()
    data class Success(val daftar_karakter: List<Karakter>) : HomeState()
    data class Error(val pesan_error: String) : HomeState()
}
