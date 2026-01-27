package com.jrkg.jrkgbites

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FavoriteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.favorites)

        // 1. Load the Data using the Restaurant class
        val restaurantList = loadRestaurantsFromJson()

        // 2. Setup Recently Added (Top 6)
        val recentlyAddedList = restaurantList.take(6)
        val recentRecycler = findViewById<RecyclerView>(R.id.recently_added_recycler)
        recentRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recentRecycler.adapter = RestaurantAdapter(this, recentlyAddedList)

        // 3. Setup Category Section (Next 12)
        val categoryList = restaurantList.drop(6).take(12)
        val categoryRecycler = findViewById<RecyclerView>(R.id.category_recycler_id)
        categoryRecycler.layoutManager = GridLayoutManager(this, 2)
        categoryRecycler.adapter = RestaurantAdapter(this, categoryList)

        // 4. Setup "See All" Click
        val seeAllBtn = findViewById<TextView>(R.id.see_all_category)
        seeAllBtn.setOnClickListener {
            val intent = Intent(this, SeeAllRestaurants::class.java)
            startActivity(intent)
        }

        setupNavigation()
    }

    // This is the updated loading function to clear your build errors
    private fun loadRestaurantsFromJson(): List<Restaurant> {
        return try {
            // Make sure the filename here matches your actual JSON file (JRKGBites.json or restaurants.json)
            val jsonString = assets.open("JRKGBites.json").bufferedReader().use { it.readText() }
            val listType = object : TypeToken<List<Restaurant>>() {}.type
            Gson().fromJson(jsonString, listType)
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun setupNavigation() {
        val homeBtn = findViewById<ImageView>(R.id.home_button)
        val favoritesBtn = findViewById<ImageView>(R.id.favorites_button)
        val pickerBtn = findViewById<ImageView>(R.id.picker_button)
        val searchBtn = findViewById<ImageView>(R.id.search_button)
        val profileBtn = findViewById<ImageView>(R.id.profile_button)

        favoritesBtn.isSelected = true
        pickerBtn.setOnClickListener { startActivity(Intent(this, PickerActivity::class.java)) }
        homeBtn.setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        searchBtn.setOnClickListener { startActivity(Intent(this, SearchActivity::class.java)) }
        profileBtn.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
    }
}