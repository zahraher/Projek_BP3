package com.bp3.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HasilPerhitunganActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil_perhitungan)

        // Ambil data dari intent (jika ada)
        val namaAnak = intent.getStringExtra("NAMA_ANAK")
        val usia = intent.getStringExtra("USIA")

        findViewById<TextView>(R.id.tvNamaAnak).text = namaAnak
        findViewById<TextView>(R.id.tvUsia).text = usia // Perbaikan di sini

        // Setup tombol
        findViewById<Button>(R.id.btnBeranda).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnCetakLaporan).setOnClickListener {
            // Logika untuk mencetak laporan
        }
    }
}
