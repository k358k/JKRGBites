package com.jrkg.jrkgbites

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.jrkg.jrkgbites.model.Restaurant

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile) // Ensure your XML file is named profile.xml

        // 1. Initialize Stats and Data
        // We load the JSON to get the real count of favorites
        val restaurantList = loadRestaurantsFromJson()
        val favoritesCount = restaurantList.count { it.isFavorite }

        // Note: 'Never Again' count will come from SwipeManager eventually.
        // For now, we set it to 0 or a mock number.
        val neverAgainCount = 0

        // 2. Link UI Elements
        val favCountText = findViewById<TextView>(R.id.fav_count_text)
        val neverAgainText = findViewById<TextView>(R.id.never_again_count_text)
        val locationSwitch = findViewById<SwitchMaterial>(R.id.location_switch)
        val locationStatus = findViewById<TextView>(R.id.location_status_text)
        val logoutBtn = findViewById<Button>(R.id.logout_button)

        // 3. Set the Dynamic Data to the UI
        favCountText.text = favoritesCount.toString()
        neverAgainText.text = neverAgainCount.toString()

        // 4. Set up the Location Switch logic
        locationSwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                locationStatus.text = "Location Enabled"
                Toast.makeText(this, "Near-me suggestions active", Toast.LENGTH_SHORT).show()
            } else {
                locationStatus.text = "Location Disabled"
                Toast.makeText(this, "Showing all restaurants", Toast.LENGTH_SHORT).show()
            }
        }

        // 5. Team-Safe Logout Logic
        logoutBtn.setOnClickListener {
            // We use a Toast instead of an Intent so we don't 'clash' with
            // the other team's LoginActivity name before they finish it.
            Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show()

            /* UNCOMMENT THIS ONCE THE LOGIN TEAM PUSHES THEIR WORK:
               val intent = Intent(this, LoginActivity::class.java)
               intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
               startActivity(intent)
               finish()
            */
        }

        // 6. Set up the Navigation
        setupNavigation()
    }

    /**
     * Loads the restaurant list from assets to calculate user statistics.
     */
    private fun loadRestaurantsFromJson(): List<Restaurant> {
        return try {
            val jsonString = assets.open("JRKGBites.json").bufferedReader().use { it.readText() }
            val listType = object : TypeToken<List<Restaurant>>() {}.type
            Gson().fromJson(jsonString, listType)
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Handles the bottom navigation bar logic.
     */
    private fun setupNavigation() {
        val homeBtn = findViewById<ImageView>(R.id.home_button)
        val favoritesBtn = findViewById<ImageView>(R.id.favorites_button)
        val pickerBtn = findViewById<ImageView>(R.id.picker_button)
        val searchBtn = findViewById<ImageView>(R.id.search_button)
        val profileBtn = findViewById<ImageView>(R.id.profile_button)

        // Highlight current page
        profileBtn.isSelected = true

        homeBtn.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        favoritesBtn.setOnClickListener {
            startActivity(Intent(this, FavoriteActivity::class.java))
        }

        pickerBtn.setOnClickListener {
            startActivity(Intent(this, PickerActivity::class.java))
        }

        searchBtn.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        // No listener needed for profileBtn because we are already here
    }
}