package com.bp3.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PengukuranAdapter(private var listPengukuran: List<Pengukuran>) : RecyclerView.Adapter<PengukuranAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pengukuran_terakhir, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pengukuran = listPengukuran[position]
        holder.bind(pengukuran)
    }

    override fun getItemCount(): Int {
        return listPengukuran.size
    }

    fun updateData(newList: List<Pengukuran>) {
        listPengukuran = newList
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTanggal: TextView = itemView.findViewById(R.id.tvTanggal)
        private val tvTinggiBadan: TextView = itemView.findViewById(R.id.tvTinggiBadan)
        private val tvBeratBadan: TextView = itemView.findViewById(R.id.tvBeratBadan)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)

        fun bind(pengukuran: Pengukuran) {
            tvTanggal.text = pengukuran.tanggal
            tvTinggiBadan.text = "Tinggi Badan\n${pengukuran.tinggiBadan}"
            tvBeratBadan.text = "Berat Badan\n${pengukuran.beratBadan}"
            tvStatus.text = pengukuran.status

            when (pengukuran.status.lowercase()) {
                "normal" -> tvStatus.setBackgroundResource(R.drawable.bg_status_normal)
                "gejala" -> tvStatus.setBackgroundResource(R.drawable.bg_status_gejala)
                "stunting" -> tvStatus.setBackgroundResource(R.drawable.bg_status_stunting)
            }
        }
    }
}
