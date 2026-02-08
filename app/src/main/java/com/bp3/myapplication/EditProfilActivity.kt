package com.bp3.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProfilActivity : AppCompatActivity() {

    private lateinit var etNamaLengkap: EditText
    private lateinit var etEmail: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profil)

        etNamaLengkap = findViewById(R.id.etNamaLengkap)
        etEmail = findViewById(R.id.etEmail)

        // Menampilkan data pengguna yang sedang login (sekarang menggunakan data statis)
        etNamaLengkap.setText("Zahra Herlian Naufal")
        etEmail.setText("zara@gmail.com")

        findViewById<ImageView>(R.id.ivBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnBatal).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnSimpan).setOnClickListener {
            saveProfileData()
        }
    }

    private fun saveProfileData() {
        val newName = etNamaLengkap.text.toString().trim()
        val newEmail = etEmail.text.toString().trim()

        if (newName.isEmpty() || newEmail.isEmpty()) {
            Toast.makeText(this, "Nama dan email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        // TODO: Ganti dengan logika penyimpanan data profil yang sesungguhnya
        // Contoh: Menyimpan ke SharedPreferences atau database

        Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
        finish()
    }
}
