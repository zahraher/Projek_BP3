package com.bp3.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class EdukasiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edukasi)

        setupRecyclerView()
        setupBottomNavigation()

        findViewById<ImageView>(R.id.ivBack).setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        val rvEdukasi = findViewById<RecyclerView>(R.id.rvEdukasi)
        val edukasiList = listOf(
            Edukasi("Apa itu Stunting?", "Stunting adalah kondisi gagal tumbuh pada anak akibat kekurangan...", R.drawable.book_artikel),
            Edukasi("Penyebab Stunting", "Penyebab stunting sebenarnya buka hanya diakibatkan dari...", R.drawable.danger),
            Edukasi("Dampak Stunting?", "Stunting berdampak terhadap tingkat kecerdasan, kerentanan...", R.drawable.heart),
            Edukasi("Pencegahan Stunting", "Pencegahan dapat dilakukan dengan ppemberian gizi yang...", R.drawable.check)
        )

        val adapter = EdukasiAdapter(edukasiList)
        rvEdukasi.adapter = adapter
        rvEdukasi.layoutManager = LinearLayoutManager(this)
    }

    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigationView.selectedItemId = R.id.nav_education // Set item aktif
        bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
                R.id.nav_data -> {
                    startActivity(Intent(this, DataIbuAnakActivity::class.java))
                    true
                }
                R.id.nav_education -> true // Sudah di halaman ini
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfilActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
