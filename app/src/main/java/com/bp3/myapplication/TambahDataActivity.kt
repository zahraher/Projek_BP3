package com.bp3.myapplication

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class TambahDataActivity : AppCompatActivity() {

    private lateinit var etTanggalPengukuran: EditText
    private lateinit var etNamaAnak: EditText
    private lateinit var etNamaIbu: EditText
    private lateinit var etUsiaAnak: EditText
    private lateinit var etTinggiBadan: EditText
    private lateinit var etBeratBadan: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_data)

        etTanggalPengukuran = findViewById(R.id.etTanggalPengukuran)
        etNamaAnak = findViewById(R.id.etNamaAnak)
        etNamaIbu = findViewById(R.id.etNamaIbu)
        etUsiaAnak = findViewById(R.id.etUsiaAnak)
        etTinggiBadan = findViewById(R.id.etTinggiBadan)
        etBeratBadan = findViewById(R.id.etBeratBadan)

        etTanggalPengukuran.setOnClickListener {
            showDatePickerDialog()
        }

        findViewById<Button>(R.id.btnHitungZScore).setOnClickListener {
            saveData()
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

    private fun saveData() {
        val tanggal = etTanggalPengukuran.text.toString().trim()
        val namaAnak = etNamaAnak.text.toString().trim()
        val namaIbu = etNamaIbu.text.toString().trim()
        val usia = etUsiaAnak.text.toString().trim()
        val tinggi = etTinggiBadan.text.toString().trim()
        val berat = etBeratBadan.text.toString().trim()

        if (tanggal.isEmpty() || namaAnak.isEmpty() || namaIbu.isEmpty() || usia.isEmpty() || tinggi.isEmpty() || berat.isEmpty()) {
            Toast.makeText(this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show()
            return
        }

        val pengukuranAwal = Pengukuran(tanggal, "$tinggi cm", "$berat kg", "normal") // Status default
        val anakBaru = Anak(
            namaAnak, namaIbu, "normal", "$usia bulan", "Laki-laki", // Jenis kelamin default
            "$tinggi cm", "$berat kg", mutableListOf(pengukuranAwal)
        )

        DataRepository.addAnak(anakBaru)
        Toast.makeText(this, "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show()
        finish()
    }
}
