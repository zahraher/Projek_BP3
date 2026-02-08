package com.bp3.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DetailArtikelActivity : AppCompatActivity() {

    private lateinit var allArticles: List<Edukasi>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_artikel)

        // Initialize all articles
        allArticles = listOf(
            Edukasi("Apa itu Stunting?", getString(R.string.stunting_content), R.drawable.book_artikel, "Pengenalan"),
            Edukasi("Penyebab Stunting", getString(R.string.penyebab_content), R.drawable.danger, "Penyebab"),
            Edukasi("Dampak Stunting?", getString(R.string.dampak_content), R.drawable.heart, "Dampak"),
            Edukasi("Pencegahan Stunting", "Pencegahan dapat dilakukan dengan pemberian gizi yang...", R.drawable.check, "Pencegahan")
        )

        // Get data from intent
        val title = intent.getStringExtra("TITLE")

        // Find the selected article
        val article = allArticles.find { it.title == title }

        // Populate views
        article?.let { populateArticleDetails(it) }

        // Back button
        findViewById<ImageView>(R.id.ivBack).setOnClickListener {
            finish()
        }
    }

    private fun populateArticleDetails(article: Edukasi) {
        val tvCategory = findViewById<TextView>(R.id.tvCategory)
        val ivIconDetail = findViewById<ImageView>(R.id.ivIconDetail)

        tvCategory.text = article.category
        findViewById<TextView>(R.id.tvTitleDetail).text = article.title
        ivIconDetail.setImageResource(article.icon)
        findViewById<TextView>(R.id.tvContent).text = article.description

        when (article.category) {
            "Pengenalan" -> {
                tvCategory.setBackgroundResource(R.drawable.bg_category_pengenalan)
                tvCategory.setTextColor(ContextCompat.getColor(this, R.color.orange))
                ivIconDetail.setBackgroundResource(R.drawable.bg_category_pengenalan)
            }
            "Penyebab" -> {
                tvCategory.setBackgroundResource(R.drawable.bg_category_penyebab)
                tvCategory.setTextColor(ContextCompat.getColor(this, R.color.dark_yellow_text))
                ivIconDetail.setBackgroundResource(R.drawable.bg_category_penyebab)
            }
            "Dampak" -> {
                tvCategory.setBackgroundResource(R.drawable.bg_category_dampak)
                tvCategory.setTextColor(ContextCompat.getColor(this, R.color.red))
                ivIconDetail.setBackgroundResource(R.drawable.bg_category_dampak)
            }
        }

        // Setup related articles
        setupRelatedArticles(article.title)
    }

    private fun setupRelatedArticles(currentTitle: String) {
        val rvArtikelTerkait = findViewById<RecyclerView>(R.id.rvArtikelTerkait)
        val relatedArticles = allArticles.filter { it.title != currentTitle && it.title != "Pencegahan Stunting" }

        val adapter = ArtikelTerkaitAdapter(relatedArticles) { clickedArticle ->
            val intent = Intent(this, DetailArtikelActivity::class.java)
            intent.putExtra("TITLE", clickedArticle.title)
            startActivity(intent)
            finish() // Menutup activity saat ini agar tidak menumpuk
        }
        rvArtikelTerkait.adapter = adapter
        rvArtikelTerkait.layoutManager = LinearLayoutManager(this)
        rvArtikelTerkait.isNestedScrollingEnabled = false
    }
}
