package com.jrkg.jrkgbites

import com.jrkg.jrkgbites.model.Restaurant
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
// REMOVED: com.jrkg.jrkgbites.model.Restaurant (This was causing the mismatch)

class SearchActivity : AppCompatActivity() {

    private lateinit var adapter: RestaurantAdapter
    private var fullRestaurantList = mutableListOf<Restaurant>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.search)

        // --- 1. SETUP RECYCLERVIEW ---
        val recyclerView = findViewById<RecyclerView>(R.id.search_results_recycler)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // Load data and set the adapter
        fullRestaurantList = loadRestaurantsFromJson()
        adapter = RestaurantAdapter(this, fullRestaurantList)
        recyclerView.adapter = adapter

        // --- 2. SEARCH BAR LOGIC ---
        val searchBar = findViewById<SearchView>(R.id.search_bar)
        searchBar.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
            override fun onQueryTextSubmit(query: String?): Boolean = false
        })

        // --- 3. NAVIGATION BUTTONS ---
        val homeBtn = findViewById<ImageView>(R.id.home_button)
        val favoritesBtn = findViewById<ImageView>(R.id.favorites_button)
        val pickerBtn = findViewById<ImageView>(R.id.picker_button)
        val searchBtn = findViewById<ImageView>(R.id.search_button)
        val profileBtn = findViewById<ImageView>(R.id.profile_button)

        searchBtn.isSelected = true

        homeBtn.setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        favoritesBtn.setOnClickListener { startActivity(Intent(this, FavoriteActivity::class.java)) }
        pickerBtn.setOnClickListener { startActivity(Intent(this, PickerActivity::class.java)) }
        profileBtn.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
    }

    private fun filter(text: String?) {
        val filteredList = if (text.isNullOrEmpty()) {
            fullRestaurantList
        } else {
            fullRestaurantList.filter { restaurant ->
                // The ?. ensures it only runs lowercase() if name is not null
                // The ?: "" provides an empty string fallback so contains() doesn't crash
                val name = restaurant.name?.lowercase() ?: ""
                name.contains(text.lowercase())
            }
        }
        adapter.updateList(filteredList)
    }

    private fun loadRestaurantsFromJson(): MutableList<Restaurant> {
        return try {
            // Using JRKGBites.json to stay consistent with your FavoriteActivity
            val jsonString = assets.open("JRKGBites.json").bufferedReader().use { it.readText() }
            val listType = object : TypeToken<MutableList<Restaurant>>() {}.type
            Gson().fromJson(jsonString, listType)
        } catch (e: Exception) {
            mutableListOf()
        }
    }
}