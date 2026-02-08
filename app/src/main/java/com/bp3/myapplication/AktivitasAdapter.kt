package com.bp3.myapplication

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AktivitasAdapter(private val context: Context, private val listAktivitas: List<Aktivitas>) : RecyclerView.Adapter<AktivitasAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_aktivitas_terkini, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val aktivitas = listAktivitas[position]
        holder.bind(aktivitas)
    }

    override fun getItemCount(): Int {
        return listAktivitas.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvName)
        private val tvMeasurement: TextView = itemView.findViewById(R.id.tvMeasurement)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)

        fun bind(aktivitas: Aktivitas) {
            tvName.text = aktivitas.nama
            tvMeasurement.text = aktivitas.pengukuran
            tvStatus.text = aktivitas.status

            val backgroundResId = when (aktivitas.status.lowercase()) {
                "normal" -> R.drawable.bg_status_normal
                "gejala" -> R.drawable.bg_status_gejala
                "stunting" -> R.drawable.bg_status_stunting
                else -> R.drawable.circle // Fallback
            }
            tvStatus.setBackgroundResource(backgroundResId)

            itemView.setOnClickListener {
                val anak = DataRepository.listAnak.find { it.nama == aktivitas.nama }
                anak?.let {
                    val intent = Intent(context, DetailAnakActivity::class.java).apply {
                        putExtra("ANAK_DATA", it)
                    }
                    context.startActivity(intent)
                }
            }
        }
    }
}
