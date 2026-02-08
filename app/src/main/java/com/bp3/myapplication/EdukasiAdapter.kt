package com.bp3.myapplication

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EdukasiAdapter(private val listEdukasi: List<Edukasi>) : RecyclerView.Adapter<EdukasiAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_edukasi, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val edukasi = listEdukasi[position]
        holder.bind(edukasi)
    }

    override fun getItemCount(): Int {
        return listEdukasi.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivIcon: ImageView = itemView.findViewById(R.id.ivIcon)
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        private val tvReadMore: TextView = itemView.findViewById(R.id.tvReadMore)

        fun bind(edukasi: Edukasi) {
            ivIcon.setImageResource(edukasi.icon)
            tvTitle.text = edukasi.title
            tvDescription.text = edukasi.description

            tvReadMore.setOnClickListener {
                val context = itemView.context
                val intent = Intent(context, DetailArtikelActivity::class.java).apply {
                    putExtra("TITLE", edukasi.title)
                }
                context.startActivity(intent)
            }
        }
    }
}
