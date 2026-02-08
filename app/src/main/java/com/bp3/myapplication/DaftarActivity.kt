package com.bp3.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DaftarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daftar)

        val etNama = findViewById<EditText>(R.id.et_nama_daftar)
        val etEmail = findViewById<EditText>(R.id.et_email_daftar)
        val etPassword = findViewById<EditText>(R.id.et_password_daftar)
        val etKonfirmasiPassword = findViewById<EditText>(R.id.et_konfirmasi_password_daftar)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)
        val tvMasuk = findViewById<TextView>(R.id.tvMasuk)

        // Mengisi EditText dengan data dummy
        etNama.setText("Zara")
        etEmail.setText("zara@gmail.com")
        etPassword.setText("123456")
        etKonfirmasiPassword.setText("123456")

        btnDaftar.setOnClickListener {
            val intent = Intent(this, MasukActivity::class.java)
            // Mengirim data yang sudah diisi ke MasukActivity
            intent.putExtra("USERNAME", etEmail.text.toString())
            intent.putExtra("PASSWORD", etPassword.text.toString())
            startActivity(intent)
        }

        tvMasuk.setOnClickListener {
            val intent = Intent(this, MasukActivity::class.java)
            startActivity(intent)
        }
    }
}
