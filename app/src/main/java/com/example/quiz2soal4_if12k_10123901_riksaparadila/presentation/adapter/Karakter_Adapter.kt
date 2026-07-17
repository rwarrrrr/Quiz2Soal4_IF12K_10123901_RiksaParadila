package com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.quiz2soal4_if12k_10123901_riksaparadila.databinding.ItemKarakterBinding
import com.example.quiz2soal4_if12k_10123901_riksaparadila.domain.model.Karakter

/**
 * Adapter RecyclerView untuk menampilkan daftar Karakter.
 * Menggunakan ListAdapter untuk efisiensi pembaruan data.
 */
class Karakter_Adapter(private val padaItemKlik: (Karakter) -> Unit) :
    ListAdapter<Karakter, Karakter_Adapter.KarakterViewHolder>(DiffCallback) {

    class KarakterViewHolder(
        private val binding: ItemKarakterBinding,
        private val padaItemKlik: (Karakter) -> Unit
    ) :
        RecyclerView.ViewHolder(binding.root) {
        fun ikat(item: Karakter) {
            binding.namaKarakter.text = item.nama_karakter
            binding.statusKarakter.text = item.status_karakter

            // Menggunakan Glide untuk memuat gambar
            Glide.with(binding.root.context)
                .load(item.gambar_karakter)
                .into(binding.gambarKarakter)

            binding.root.setOnClickListener {
                padaItemKlik(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KarakterViewHolder {
        val binding = ItemKarakterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return KarakterViewHolder(binding, padaItemKlik)
    }

    override fun onBindViewHolder(holder: KarakterViewHolder, position: Int) {
        holder.ikat(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Karakter>() {
        override fun areItemsTheSame(item_lama: Karakter, item_baru: Karakter): Boolean {
            return item_lama.id_karakter == item_baru.id_karakter
        }

        override fun areContentsTheSame(item_lama: Karakter, item_baru: Karakter): Boolean {
            return item_lama == item_baru
        }
    }
}
