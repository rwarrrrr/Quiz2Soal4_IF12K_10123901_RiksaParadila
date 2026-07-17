package com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.quiz2soal4_if12k_10123901_riksaparadila.databinding.ActivityDetailBinding
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.model.Karakter
import com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.adapter.Episode_Adapter

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val karakter = intent.getSerializableExtra(EXTRA_KARAKTER) as? Karakter
        karakter?.let { tampilkanDetail(it) }
    }

    private fun tampilkanDetail(karakter: Karakter) {
        binding.collapsingToolbar.title = karakter.nama_karakter
        
        Glide.with(this)
            .load(karakter.gambar_karakter)
            .into(binding.gambarDetail)

        binding.statusDetail.text = "Status: ${karakter.status_karakter}"
        binding.spesiesDetail.text = "Spesies: ${karakter.spesies_karakter}"
        binding.genderDetail.text = "Gender: ${karakter.gender_karakter}"
        binding.asalDetail.text = "Asal: ${karakter.asal_karakter}"
        binding.lokasiDetail.text = "Lokasi Terakhir: ${karakter.lokasi_karakter}"

        // Menampilkan daftar episode
        val adapterEpisode = Episode_Adapter(karakter.episode_karakter)
        binding.rvEpisode.adapter = adapterEpisode
    }

    companion object {
        const val EXTRA_KARAKTER = "extra_karakter"
    }
}
