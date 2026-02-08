package com.bp3.myapplication

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class TambahAntropometriActivity : AppCompatActivity() {

    private lateinit var etTanggalPengukuran: EditText
    private lateinit var etUsiaAnak: EditText
    private lateinit var etTinggiBadan: EditText
    private lateinit var etBeratBadan: EditText
    private var namaAnak: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_antropometri)

        etTanggalPengukuran = findViewById(R.id.etTanggalPengukuran)
        etUsiaAnak = findViewById(R.id.etUsiaAnak)
        etTinggiBadan = findViewById(R.id.etTinggiBadan)
        etBeratBadan = findViewById(R.id.etBeratBadan)

        namaAnak = intent.getStringExtra("NAMA_ANAK")

        etTanggalPengukuran.setOnClickListener {
            showDatePickerDialog()
        }

        findViewById<Button>(R.id.btnHitungZScore).setOnClickListener {
            calculateAndShowResult()
        }
    }

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(year, month, dayOfMonth)
                val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                etTanggalPengukuran.setText(dateFormat.format(selectedDate.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.show()
    }

    private fun calculateAndShowResult() {
        val tanggal = etTanggalPengukuran.text.toString().trim()
        val usia = etUsiaAnak.text.toString().trim()
        val tinggi = etTinggiBadan.text.toString().trim()
        val berat = etBeratBadan.text.toString().trim()

        if (tanggal.isEmpty() || usia.isEmpty() || tinggi.isEmpty() || berat.isEmpty()) {
            Toast.makeText(this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show()
            return
        }

        // Simpan data pengukuran baru
        namaAnak?.let {
            val pengukuranBaru = Pengukuran(tanggal, "$tinggi cm", "$berat kg", "normal") // Status default
            DataRepository.addPengukuranToAnak(it, pengukuranBaru)
        }

        // Buka halaman hasil
        val intent = Intent(this, HasilPerhitunganActivity::class.java).apply {
            putExtra("NAMA_ANAK", namaAnak)
            putExtra("USIA", usia)
        }
        startActivity(intent)
    }
}
