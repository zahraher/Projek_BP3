package com.bp3.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DataIbuAnakAdapter(
    private var listAnak: List<Anak>,
    private val onItemClick: (Anak) -> Unit
) : RecyclerView.Adapter<DataIbuAnakAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_ibu_anak, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val anak = listAnak[position]
        holder.bind(anak)
        holder.itemView.setOnClickListener { onItemClick(anak) }
    }

    override fun getItemCount(): Int {
        return listAnak.size
    }

    fun updateData(newList: List<Anak>) {
        listAnak = newList
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNamaAnak: TextView = itemView.findViewById(R.id.tvNamaAnak)
        private val tvNamaIbu: TextView = itemView.findViewById(R.id.tvNamaIbu)
        private val tvUsia: TextView = itemView.findViewById(R.id.tvUsia)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        private val tvTanggal: TextView = itemView.findViewById(R.id.tvTanggal)

        fun bind(anak: Anak) {
            tvNamaAnak.text = anak.nama
            tvNamaIbu.text = anak.namaIbu // Perbaikan di sini
            tvUsia.text = "Usia: ${anak.usia}"
            tvStatus.text = anak.status
            tvTanggal.text = "Terakhir posyandu: ${anak.riwayatPengukuran.firstOrNull()?.tanggal ?: "-"}"

            val backgroundResId = when (anak.status.lowercase()) {
                "normal" -> R.drawable.bg_status_normal
                "gejala" -> R.drawable.bg_status_gejala
                "stunting" -> R.drawable.bg_status_stunting
                else -> R.drawable.circle // Fallback
            }
            tvStatus.setBackgroundResource(backgroundResId)
        }
    }
}
