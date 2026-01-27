package com.jrkg.jrkgbites

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home) // Loads your home.xml layout

        // 1. Link your navigation buttons
        val homeBtn = findViewById<ImageView>(R.id.home_button)
        val favoritesBtn = findViewById<ImageView>(R.id.favorites_button)
        val pickerBtn = findViewById<ImageView>(R.id.picker_button)
        val searchBtn = findViewById<ImageView>(R.id.search_button)
        val profileBtn = findViewById<ImageView>(R.id.profile_button)

        // 2. Make the Home icon glow orange immediately
        homeBtn.isSelected = true

        // 3. Set up the navigation to the OTHER pages
        pickerBtn.setOnClickListener {
            val intent = Intent(this, PickerActivity::class.java)
            startActivity(intent)
        }

        favoritesBtn.setOnClickListener {
            val intent = Intent(this, FavoriteActivity::class.java)
            startActivity(intent)
        }

        searchBtn.setOnClickListener {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }

        profileBtn.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}

// https://gemini.google.com/app/16f8b89c11dd291f