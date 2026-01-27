package com.jrkg.jrkgbites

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

        // 1. Load EVERY restaurant using the new Restaurant class
        val fullList = loadRestaurantsFromJson()

        // 2. Setup the Grid (showing everything)
        val recycler = findViewById<RecyclerView>(R.id.all_restaurants_recycler)
        recycler.layoutManager = GridLayoutManager(this, 2)

        // This now works perfectly with your updated Adapter!
        recycler.adapter = RestaurantAdapter(this, fullList)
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