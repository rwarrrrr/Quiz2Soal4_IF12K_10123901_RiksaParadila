package com.example.quiz2soal4_if12k_10123901_riksaparadila.presentation.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Episode_Adapter(private val daftarEpisode: List<String>) :
    RecyclerView.Adapter<Episode_Adapter.EpisodeViewHolder>() {

    class EpisodeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textView: TextView = view.findViewById(android.R.id.text1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_1, parent, false)
        return EpisodeViewHolder(view)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        val url = daftarEpisode[position]
        // Mengambil nomor episode dari URL (contoh: .../episode/1 -> Episode 1)
        val nomorEpisode = url.substringAfterLast("/")
        holder.textView.text = "Episode $nomorEpisode"
    }

    override fun getItemCount() = daftarEpisode.size
}
