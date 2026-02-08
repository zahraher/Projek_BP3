package com.bp3.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DataIbuAnakActivity : AppCompatActivity() {

    private lateinit var rvDataIbuAnak: RecyclerView
    private lateinit var adapter: DataIbuAnakAdapter
    private lateinit var tabIbuDanAnak: TextView
    private lateinit var tabAnak: TextView
    private lateinit var anakFilters: View
    private lateinit var btnNormal: TextView
    private lateinit var btnGejala: TextView
    private lateinit var btnStunting: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data_ibu_anak)

        rvDataIbuAnak = findViewById(R.id.rvDataIbuAnak)
        tabIbuDanAnak = findViewById(R.id.tabIbuDanAnak)
        tabAnak = findViewById(R.id.tabAnak)
        anakFilters = findViewById(R.id.anakFilters)
        btnNormal = findViewById(R.id.btnNormal)
        btnGejala = findViewById(R.id.btnGejala)
        btnStunting = findViewById(R.id.btnStunting)

        setupRecyclerView()
        setupTabs()
        setupFilters()
        setupFab()
        setupBottomNavigation()
    }

    override fun onResume() {
        super.onResume()
        adapter.updateData(DataRepository.listAnak)
        updateTabStyles(isIbuDanAnakSelected = true)
        anakFilters.visibility = View.GONE
    }

    private fun setupRecyclerView() {
        adapter = DataIbuAnakAdapter(DataRepository.listAnak) { anak ->
            val intent = Intent(this, DetailAnakActivity::class.java)
            intent.putExtra("ANAK_DATA", anak)
            startActivity(intent)
        }
        rvDataIbuAnak.adapter = adapter
        rvDataIbuAnak.layoutManager = LinearLayoutManager(this)
    }

    private fun setupTabs() {
        tabIbuDanAnak.setOnClickListener {
            updateTabStyles(isIbuDanAnakSelected = true)
            anakFilters.visibility = View.GONE
            adapter.updateData(DataRepository.listAnak)
        }

        tabAnak.setOnClickListener {
            updateTabStyles(isIbuDanAnakSelected = false)
            anakFilters.visibility = View.VISIBLE
            adapter.updateData(emptyList()) // Kosongkan saat tab anak diklik
            updateFilterStyles(normal = false, gejala = false, stunting = false)
        }
    }

    private fun setupFilters() {
        btnNormal.setOnClickListener {
            filterData("normal")
            updateFilterStyles(normal = true)
        }
        btnGejala.setOnClickListener {
            filterData("gejala")
            updateFilterStyles(gejala = true)
        }
        btnStunting.setOnClickListener {
            filterData("stunting")
            updateFilterStyles(stunting = true)
        }
    }

    private fun filterData(status: String) {
        val filteredList = DataRepository.listAnak.filter { it.status.equals(status, ignoreCase = true) }
        adapter.updateData(filteredList)
    }

    private fun updateTabStyles(isIbuDanAnakSelected: Boolean) {
        if (isIbuDanAnakSelected) {
            tabIbuDanAnak.setBackgroundResource(R.drawable.bg_tab_selected)
            tabIbuDanAnak.setTextColor(getColor(R.color.white))
            tabAnak.background = null
            tabAnak.setTextColor(getColor(R.color.black))
        } else {
            tabAnak.setBackgroundResource(R.drawable.bg_tab_selected)
            tabAnak.setTextColor(getColor(R.color.white))
            tabIbuDanAnak.background = null
            tabIbuDanAnak.setTextColor(getColor(R.color.black))
        }
    }

    private fun updateFilterStyles(normal: Boolean = false, gejala: Boolean = false, stunting: Boolean = false) {
        btnNormal.background = if (normal) getDrawable(R.drawable.bg_tab_selected) else null
        btnNormal.setTextColor(if (normal) getColor(R.color.white) else getColor(R.color.black))

        btnGejala.background = if (gejala) getDrawable(R.drawable.bg_tab_selected) else null
        btnGejala.setTextColor(if (gejala) getColor(R.color.white) else getColor(R.color.black))

        btnStunting.background = if (stunting) getDrawable(R.drawable.bg_tab_selected) else null
        btnStunting.setTextColor(if (stunting) getColor(R.color.white) else getColor(R.color.black))
    }

    private fun setupFab() {
        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            startActivity(Intent(this, TambahDataActivity::class.java))
        }
    }

    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigationView.selectedItemId = R.id.nav_data
        bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
                R.id.nav_data -> true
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
