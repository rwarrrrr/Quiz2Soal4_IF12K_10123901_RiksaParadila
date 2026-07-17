package com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.home

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.quiz2soal4_if12k_10123901_riksaparadila.databinding.ActivityHomeBinding
import com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.adapter.Karakter_Adapter
import dagger.hilt.android.AndroidEntryPoint

import android.content.Intent
import com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.detail.DetailActivity

/**
 * quiz 2 parsing api
 * soal 4 rick and morty
 * Riksa Paradila - 10123901 - IF 12 K
 */
@AndroidEntryPoint
class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel: HomeViewModel by viewModels()
    private val adapter_karakter by lazy {
        Karakter_Adapter { karakter ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_KARAKTER, karakter)
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        atur_recyclerview()
        observasi_state()
    }

    private fun atur_recyclerview() {
        binding.rvKarakter.adapter = adapter_karakter
    }

    private fun observasi_state() {
        viewModel.state_halaman.observe(this) { state ->
            when (state) {
                is HomeState.Loading -> {
                    binding.loadingIndicator.visibility = View.VISIBLE
                    binding.rvKarakter.visibility = View.GONE
                    binding.tvPesanError.visibility = View.GONE
                }
                is HomeState.Success -> {
                    binding.loadingIndicator.visibility = View.GONE
                    binding.rvKarakter.visibility = View.VISIBLE
                    binding.tvPesanError.visibility = View.GONE
                    adapter_karakter.submitList(state.daftar_karakter)
                }
                is HomeState.Error -> {
                    binding.loadingIndicator.visibility = View.GONE
                    binding.rvKarakter.visibility = View.GONE
                    binding.tvPesanError.visibility = View.VISIBLE
                    binding.tvPesanError.text = state.pesan_error
                    Toast.makeText(this, state.pesan_error, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
