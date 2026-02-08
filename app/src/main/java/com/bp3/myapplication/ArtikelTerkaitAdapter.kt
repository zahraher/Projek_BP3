package com.bp3.myapplication

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ArtikelTerkaitAdapter(
    private val listArtikel: List<Edukasi>,
    private val onItemClick: (Edukasi) -> Unit
) : RecyclerView.Adapter<ArtikelTerkaitAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_artikel_terkait, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val artikel = listArtikel[position]
        holder.bind(artikel, onItemClick)
    }

    override fun getItemCount(): Int {
        return listArtikel.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivIcon: ImageView = itemView.findViewById(R.id.ivIcon)
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)

        fun bind(artikel: Edukasi, onItemClick: (Edukasi) -> Unit) {
            ivIcon.setImageResource(artikel.icon)
            tvTitle.text = artikel.title

            itemView.setOnClickListener {
                onItemClick(artikel)
            }
        }
    }
}
