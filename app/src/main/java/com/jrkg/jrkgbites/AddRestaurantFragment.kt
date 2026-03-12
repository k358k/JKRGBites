package com.jrkg.jrkgbites

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController // Use this for NavGraph
import com.jrkg.jrkgbites.data.api.RetrofitInstance
import com.jrkg.jrkgbites.data.api.RestaurantDto
import com.jrkg.jrkgbites.databinding.FragmentAddRestaurantBinding
import kotlinx.coroutines.launch
import java.util.UUID

class AddRestaurantFragment : Fragment(R.layout.fragment_add_restaurant) {

    private var _binding: FragmentAddRestaurantBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentAddRestaurantBinding.bind(view)

        binding.btnSave.setOnClickListener {
            saveRestaurant()
        }
    }

    private fun saveRestaurant() {
        val nameInput = binding.etName.text.toString().trim()
        val categoryInput = binding.etCategory.text.toString().trim()
        val cuisineInput = binding.etCuisine.text.toString().trim()
        val levelInput = binding.etLevel.text.toString().trim()
        val locationInput = binding.etLocation.text.toString().trim()

        if (nameInput.isEmpty()) {
            binding.tilName.error = "Name is required"
            return
        } else {
            binding.tilName.error = null
        }

        val newRestaurant = RestaurantDto(
            id = UUID.randomUUID().toString(),
            name = nameInput,
            category = categoryInput,
            cuisine = cuisineInput,
            level = levelInput,
            location = locationInput,
            lat = "0.0",
            lng = "0.0",
            logoResourceName = "default_logo",
            tags = emptyList(),
            addedBy = "Current User",
            isPublic = false
        )

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                RetrofitInstance.restaurantApi.createRestaurant(newRestaurant)
                Toast.makeText(context, "Saved Successfully!", Toast.LENGTH_SHORT).show()

                // This is the correct way to close the screen with NavGraph
                findNavController().popBackStack()

            } catch (e: Exception) {
                Toast.makeText(context, "Server Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}