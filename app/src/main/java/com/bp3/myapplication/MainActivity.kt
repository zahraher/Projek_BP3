package com.bp3.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupArticleRecyclerView()
        setupAktivitasRecyclerView()
        setupBottomNavigation()
    }

    override fun onResume() {
        super.onResume()
        // Refresh data artikel dan aktivitas terkini
        setupArticleRecyclerView()
        setupAktivitasRecyclerView()
    }

    private fun setupArticleRecyclerView() {
        val rvArticles = findViewById<RecyclerView>(R.id.rvArticles)
        val articleList = listOf(
            Article("Apa itu Stunting?", "Stunting adalah kondisi gagal tumbuh pada " +
                    "anak akibat kekurangan gizi kronis, terutama " +
                    "dalam  1000 hari pertama kehidupan. Anak " +
                    "dengan stunting  memiliki....", R.drawable.book_artikel),
            Article("Penyebab Stunting", "Penyebab stunting bersifat multifaktorial, tidak " +
                    "hanya disebabkan oleh satu faktor saja. Berikut " +
                    "adalah faktor-faktor penyebab stunting yaitu....", R.drawable.danger),
            Article("Dampak Stunting?", "Dampak stunting sangat berbahaya bagi masa " +
                    "depan anak dan bangsa. berikut adalah dampak-" +
                    "dampak yang dapat ditimbulkan yaitu ..", R.drawable.heart)
        )

        val adapter = ArticleAdapter(articleList) { article ->
            val intent = Intent(this, DetailArtikelActivity::class.java).apply {
                putExtra("TITLE", article.title)
            }
            startActivity(intent)
        }
        rvArticles.adapter = adapter
        rvArticles.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
    }

    private fun setupAktivitasRecyclerView() {
        val rvAktivitas = findViewById<RecyclerView>(R.id.rvAktivitas)
        // Mengambil data dari DataRepository
        val aktivitasList = DataRepository.listAnak.map {
            Aktivitas(it.nama, "Pengukuran baru • 2 jam lalu", it.status)
        }

        val adapter = AktivitasAdapter(this, aktivitasList)
        rvAktivitas.adapter = adapter
        rvAktivitas.layoutManager = LinearLayoutManager(this)
        // Atasi masalah scroll di dalam ScrollView
        rvAktivitas.isNestedScrollingEnabled = false
    }

    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigationView.selectedItemId = R.id.nav_home
        bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> true // Sudah di halaman beranda
                R.id.nav_data -> {
                    startActivity(Intent(this, DataIbuAnakActivity::class.java))
                    true
                }
                R.id.nav_education -> {
                    startActivity(Intent(this, EdukasiActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfilActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
