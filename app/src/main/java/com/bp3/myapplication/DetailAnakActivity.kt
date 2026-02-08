package com.bp3.myapplication

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class DetailAnakActivity : AppCompatActivity() {

    private lateinit var rvPengukuran: RecyclerView
    private lateinit var adapter: PengukuranAdapter
    private lateinit var anak: Anak

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_anak)

        // Ambil data anak dari intent dengan cara yang aman untuk semua versi Android
        val anakData: Anak? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("ANAK_DATA", Anak::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Anak>("ANAK_DATA")
        }

        if (anakData == null) {
            // Jika tidak ada data, tutup activity
            finish()
            return
        }
        anak = anakData

        setupView()
        setupRecyclerView()
        setupActionButtons()
    }

    override fun onResume() {
        super.onResume()
        // Refresh data jika ada perubahan dari activity lain
        DataRepository.findAnak(anak.nama)?.let {
            anak = it
            if (::adapter.isInitialized) {
                adapter.updateData(anak.riwayatPengukuran)
            }
        }
    }

    private fun setupView() {
        findViewById<TextView>(R.id.tvHeaderTitle).text = "Detail Anak"
        findViewById<TextView>(R.id.tvNamaAnak).text = anak.nama
        findViewById<TextView>(R.id.tvNamaIbu).text = anak.namaIbu // Perbaikan di sini
        findViewById<TextView>(R.id.tvUsia).text = anak.usia
        findViewById<TextView>(R.id.tvJenisKelamin).text = anak.jenisKelamin
        findViewById<TextView>(R.id.tvTinggiBadan).text = anak.tinggiBadan
        findViewById<TextView>(R.id.tvBeratBadan).text = anak.beratBadan

        val tvStatus: TextView = findViewById(R.id.tvStatusAnak)
        tvStatus.text = anak.status
        val backgroundResId = when (anak.status.lowercase()) {
            "normal" -> R.drawable.bg_status_normal
            "gejala" -> R.drawable.bg_status_gejala
            "stunting" -> R.drawable.bg_status_stunting
            else -> R.drawable.circle
        }
        tvStatus.setBackgroundResource(backgroundResId)
    }

    private fun setupRecyclerView() {
        rvPengukuran = findViewById(R.id.rvPengukuran)
        adapter = PengukuranAdapter(anak.riwayatPengukuran)
        rvPengukuran.adapter = adapter
        rvPengukuran.layoutManager = LinearLayoutManager(this)
    }

    private fun setupActionButtons() {
        findViewById<MaterialCardView>(R.id.btnTambahPengukuran).setOnClickListener {
            val intent = Intent(this, TambahAntropometriActivity::class.java)
            intent.putExtra("NAMA_ANAK", anak.nama)
            startActivity(intent)
        }

        findViewById<MaterialCardView>(R.id.btnRiwayatPengukuran).setOnClickListener {
            val intent = Intent(this, HasilPerhitunganActivity::class.java).apply {
                putExtra("NAMA_ANAK", anak.nama)
                putExtra("USIA", anak.usia)
            }
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.ivBack).setOnClickListener {
            finish()
        }
    }
}
