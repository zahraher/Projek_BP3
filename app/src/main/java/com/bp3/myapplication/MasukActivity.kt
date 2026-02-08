package com.bp3.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MasukActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_masuk)

        // Menghubungkan variabel dengan komponen di layout XML
        val etEmail = findViewById<EditText>(R.id.et_email)
        val etPassword = findViewById<EditText>(R.id.et_password)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)
        val tvDaftar = findViewById<TextView>(R.id.tvDaftar)

        // Mengambil data yang dikirim oleh DaftarActivity
        val usernameFromDaftar = intent.getStringExtra("USERNAME")
        val passwordFromDaftar = intent.getStringExtra("PASSWORD")

        // Jika ada data, langsung isikan ke EditText
        if (usernameFromDaftar != null && passwordFromDaftar != null) {
            etEmail.setText(usernameFromDaftar)
            etPassword.setText(passwordFromDaftar)
            Log.d("MasukActivity", "Data diterima dan diisi: Username - $usernameFromDaftar")
        }

        btnMasuk.setOnClickListener {
            val inputEmail = etEmail.text.toString()
            val inputPassword = etPassword.text.toString()

            // Validasi input dengan data yang seharusnya
            if (inputEmail == "zara@gmail.com" && inputPassword == "123456") {
                // Jika cocok, pindah ke MainActivity
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish() // Menutup MasukActivity agar tidak bisa kembali
            } else {
                // Jika tidak, tampilkan pesan error
                Toast.makeText(this, "Email atau Password salah.", Toast.LENGTH_SHORT).show()
            }
        }

        tvDaftar.setOnClickListener {
            val intent = Intent(this, DaftarActivity::class.java)
            startActivity(intent)
        }
    }
}
