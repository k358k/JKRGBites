package com.jrkg.jrkgbites

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.jrkg.jrkgbites.viewmodel.MainViewModel

class RecentlyAddedFavoriteActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.see_recently_added)

        // 1. Initialize ViewModel to get the restaurant data
        viewModel = ViewModelProvider(this).get(MainViewModel::class.java)

        // 2. Initialize the RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recentRecyclerView)

        // 3. Set the 2-column grid layout (matches your search style)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // 4. Filter data: Only show restaurants marked as favorites
        // We use the list from the ViewModel so it's always up to date

        val favoriteRestaurants = viewModel.deck.value.filter { it.isFavorite }
        // 5. Set the Adapter (Reusing your existing RestaurantAdapter)
        recyclerView.adapter = RestaurantAdapter(this, favoriteRestaurants)

        // 6. Setup the bottom navigation buttons
        setupNavigation()
    }

    private fun setupNavigation() {
        // Home Button
        findViewById<ImageView>(R.id.home_button).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Use finish so "back" doesn't loop forever
        }

        // Profile Button
        findViewById<ImageView>(R.id.profile_button).setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // Search Button
        findViewById<ImageView>(R.id.search_button).setOnClickListener {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }
    }
}