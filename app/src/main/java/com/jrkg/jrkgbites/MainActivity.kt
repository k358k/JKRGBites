package com.jrkg.jrkgbites

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.jrkg.jrkgbites.data.RestaurantRepository
import com.jrkg.jrkgbites.data.UserPreferencesManager
import com.jrkg.jrkgbites.databinding.ActivityMainBinding
import com.jrkg.jrkgbites.domain.AuthManager
import com.jrkg.jrkgbites.domain.RatingManager
import com.jrkg.jrkgbites.domain.RestaurantPicker
import com.jrkg.jrkgbites.domain.SearchManager
import com.jrkg.jrkgbites.domain.SessionManager
import com.jrkg.jrkgbites.domain.SwipeManager
import com.jrkg.jrkgbites.domain.service.AuthResult
import com.jrkg.jrkgbites.domain.service.AuthService
import com.jrkg.jrkgbites.model.User
import com.jrkg.jrkgbites.services.BiometricService
import com.jrkg.jrkgbites.viewmodel.MainViewModel
import com.jrkg.jrkgbites.viewmodel.MainViewModelFactory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emptyFlow

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repository = RestaurantRepository(this)
        val biometricService = BiometricService(this)
        val prefsManager = UserPreferencesManager(this)

        val authService = object : AuthService {
            override fun login(email: String, password: String): Flow<AuthResult> = emptyFlow()
            override fun signUp(email: String, password: String, preferredName: String): Flow<AuthResult> = emptyFlow()
            override fun logout() {}
            override fun getSessionState(): Flow<User?> = MutableStateFlow(null)
        }

        val authManager = AuthManager(biometricService, prefsManager)
        val sessionManager = SessionManager(authService)
        val restaurantPicker = RestaurantPicker(repository)
        val swipeManager = SwipeManager(repository)
        val searchManager = SearchManager(repository)
        val ratingManager = RatingManager(swipeManager)

        val factory = MainViewModelFactory(
            restaurantPicker, swipeManager, searchManager, ratingManager,
            authManager, prefsManager, sessionManager
        )

        viewModel = ViewModelProvider(this, factory)[MainViewModel::class.java]

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        binding.navView.setupWithNavController(navController)


    }

}