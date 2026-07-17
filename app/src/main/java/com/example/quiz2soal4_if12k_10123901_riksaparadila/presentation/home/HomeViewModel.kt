package com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.usecase.Ambil_Daftar_Karakter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel untuk halaman Home.
 * Mengelola state dan berinteraksi dengan UseCase.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val useCase: Ambil_Daftar_Karakter
) : ViewModel() {

    private val _state_halaman = MutableLiveData<HomeState>()
    val state_halaman: LiveData<HomeState> = _state_halaman

    init {
        muat_daftar_karakter()
    }

    fun muat_daftar_karakter() {
        _state_halaman.value = HomeState.Loading
        viewModelScope.launch {
            try {
                val hasil = useCase.eksekusi()
                if (hasil.isEmpty()) {
                    _state_halaman.value = HomeState.Error("Daftar karakter kosong")
                } else {
                    _state_halaman.value = HomeState.Success(hasil)
                }
            } catch (e: Exception) {
                _state_halaman.value = HomeState.Error(e.localizedMessage ?: "Terjadi kesalahan")
            }
        }
    }
}
