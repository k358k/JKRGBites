package com.jrkg.jrkgbites

import com.jrkg.jrkgbites.model.Restaurant
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class SeeAllRestaurants : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.see_all_restaurants)

        // 1. Get the filter instruction from the Intent
        // If it's null or not there, it defaults to 'false' (show everything)
        val showOnlyFavorites = intent.getBooleanExtra("SHOW_ONLY_FAVORITES", false)

        // 2. Load the data
        val fullList = loadRestaurantsFromJson()

        // 3. Apply filtering if requested
        val displayList = if (showOnlyFavorites) {
            // Only keep restaurants where isFavorite is true
            fullList.filter { it.isFavorite }
        } else {
            fullList
        }

        // 4. Setup the Grid with the filtered list
        val recycler = findViewById<RecyclerView>(R.id.all_restaurants_recycler)
        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = RestaurantAdapter(this, displayList)
    }

    private fun loadRestaurantsFromJson(): List<Restaurant> {
        return try {
            val jsonString = assets.open("JRKGBites.json").bufferedReader().use { it.readText() }
            val listType = object : TypeToken<List<Restaurant>>() {}.type
            Gson().fromJson(jsonString, listType)
        } catch (e: Exception) {
            emptyList()
        }
    }
}