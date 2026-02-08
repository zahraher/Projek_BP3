package com.bp3.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        findViewById<ImageView>(R.id.ivEdit).setOnClickListener {
            startActivity(Intent(this, EditProfilActivity::class.java))
        }

        findViewById<ImageView>(R.id.ivBack).setOnClickListener {
            finish()
        }

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigationView.selectedItemId = R.id.nav_profile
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
                R.id.nav_education -> {
                    startActivity(Intent(this, EdukasiActivity::class.java))
                    true
                }
                R.id.nav_profile -> true // Already here
                else -> false
            }
        }
    }
}
