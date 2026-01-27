package com.jrkg.jrkgbites

import android.os.Bundle
<<<<<<< HEAD
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.viewmodel.compose.viewModel
=======
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import android.view.View
import android.widget.ImageView
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
>>>>>>> bfe1199 (Updated codes to match xml and not JC)
import com.jrkg.jrkgbites.data.RestaurantRepository
import com.jrkg.jrkgbites.data.UserPreferencesManager
import com.jrkg.jrkgbites.data.source.FakeAuthService
import com.jrkg.jrkgbites.domain.*
import com.jrkg.jrkgbites.services.BiometricService
import com.jrkg.jrkgbites.services.ShakeDetector
<<<<<<< HEAD
import com.jrkg.jrkgbites.ui.theme.JRKGBitesTheme
=======
>>>>>>> bfe1199 (Updated codes to match xml and not JC)
import com.jrkg.jrkgbites.viewmodel.MainViewModel
import com.jrkg.jrkgbites.viewmodel.MainViewModelFactory
import kotlinx.coroutines.launch

<<<<<<< HEAD
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JRKGBitesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JRKGBitesApp()
                }
            }
        }
    }
}

@Composable
fun JRKGBitesApp() {
    // Dependency Setup
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val coroutineScope = rememberCoroutineScope()

    // Data and Service Layers
    val repository = remember { RestaurantRepository(context) }
    val prefsManager = remember { UserPreferencesManager(context) }
    val biometricService = remember { BiometricService(context) }
    val shakeDetector = remember { ShakeDetector(context) }
    val authService = remember { FakeAuthService() }

    // Domain Layer
    val picker = remember { RestaurantPicker(repository) }
    val swipeManager = remember { SwipeManager(repository) }
    val searchManager = remember { SearchManager(repository) }
    val ratingManager = remember { RatingManager(swipeManager) }
    val authManager = remember { AuthManager(biometricService, prefsManager) }
    val sessionManager = remember { SessionManager(authService) }

    // ViewModel
    val viewModel: MainViewModel = viewModel(
        factory = MainViewModelFactory(
=======
class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private lateinit var shakeDetector: ShakeDetector

//  *** Navigation Icon ***
    private lateinit var homeBtn: ImageView
    private lateinit var favoritesBtn: ImageView
    private lateinit var pickerBtn: ImageView
    private lateinit var searchBtn: ImageView
    private lateinit var profileBtn: ImageView



    private lateinit var sessionTextView: TextView
    private lateinit var loginButton: Button
    private lateinit var logoutButton: Button
    private lateinit var biometricSwitch: Switch
    private lateinit var requiredAuthTextView: TextView
    private lateinit var restaurantNameTextView: TextView
    private lateinit var buttonUp: Button
    private lateinit var buttonDown: Button
    private lateinit var buttonLeft: Button
    private lateinit var buttonRight: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI elements
        sessionTextView = findViewById(R.id.session_text)
        loginButton = findViewById(R.id.login_button)
        logoutButton = findViewById(R.id.logout_button)
        biometricSwitch = findViewById(R.id.biometric_switch)
        requiredAuthTextView = findViewById(R.id.required_auth_text)
        restaurantNameTextView = findViewById(R.id.restaurant_name_text)
        buttonUp = findViewById(R.id.button_up)
        buttonDown = findViewById(R.id.button_down)
        buttonLeft = findViewById(R.id.button_left)
        buttonRight = findViewById(R.id.button_right)

        // Dependency Setup
        val context = applicationContext
        val repository = RestaurantRepository(context)
        val prefsManager = UserPreferencesManager(context)
        val biometricService = BiometricService(context)
        shakeDetector = ShakeDetector(context)
        val authService = FakeAuthService()

        // Domain Layer
        val picker = RestaurantPicker(repository)
        val swipeManager = SwipeManager(repository)
        val searchManager = SearchManager(repository)
        val ratingManager = RatingManager(swipeManager)
        val authManager = AuthManager(biometricService, prefsManager)
        val sessionManager = SessionManager(authService)

        // ViewModel
        val factory = MainViewModelFactory(
>>>>>>> bfe1199 (Updated codes to match xml and not JC)
            picker,
            swipeManager,
            searchManager,
            ratingManager,
            authManager,
            prefsManager,
<<<<<<< HEAD
            sessionManager)
    )

    // State Collection -- this block makes the UI reactive.
    val sessionState by viewModel.sessionState.collectAsState()
    val requiredAuthMethod by viewModel.requiredAuthMethod.collectAsState()
    val isBiometricPreferenceEnabled by viewModel.isBiometricPreferenceEnabled.collectAsState()
    val topRestaurant = viewModel.deck.collectAsState().value.firstOrNull()

    // ShakeDetector trigger for roulette
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                shakeDetector.start()
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                shakeDetector.stop()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        shakeDetector.setOnShakeListener { viewModel.onShakeDetected() }
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            shakeDetector.stop()
        }
    }

    // --- UI ---
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        // --- Session and Auth UI ---
        Text("Session: ${sessionState?.preferredName ?: "Logged Out"}")
        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
            Button(onClick = {
                coroutineScope.launch {
                    viewModel.login("test@jrkg.com", "password123").collect {
                        // In a real app, you'd handle the result (loading, error)
                    }
                }
            }, enabled = sessionState == null) { Text("Login") }
            Button(onClick = { viewModel.logout() }, enabled = sessionState != null) { Text("Logout") }
        }
        Divider(modifier = Modifier.padding(vertical = 8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Enable Biometric Login:")
            Spacer(Modifier.width(8.dp))
            Switch(
                checked = isBiometricPreferenceEnabled,
                onCheckedChange = { viewModel.setBiometricPreference(it) }
            )
        }
        Text(
            text = "Required Auth: $requiredAuthMethod",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // --- App Features UI ---
        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier.height(150.dp).fillMaxWidth(0.8f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = topRestaurant?.name ?: "No more restaurants!",
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )
        }
        // Gestures for Tinder-type selection
        Spacer(modifier = Modifier.height(16.dp))
        if (topRestaurant != null) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Button(onClick = { viewModel.swipe(topRestaurant, SwipeDirection.UP) }) { Text("Up") }
                Button(onClick = { viewModel.swipe(topRestaurant, SwipeDirection.DOWN) }) { Text("Down") }
                Button(onClick = { viewModel.swipe(topRestaurant, SwipeDirection.LEFT) }) { Text("Left") }
                Button(onClick = { viewModel.swipe(topRestaurant, SwipeDirection.RIGHT) }) { Text("Right") }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    JRKGBitesTheme {
        Text("JRKGBites App Preview")
=======
            sessionManager
        )
        viewModel = ViewModelProvider(this, factory).get(MainViewModel::class.java)

        // Set up Listeners
        loginButton.setOnClickListener {
            lifecycleScope.launch {
                viewModel.login("test@jrkg.com", "password123").collect {
                    // Handle login result if necessary
                }
            }
        }
        logoutButton.setOnClickListener { viewModel.logout() }
        biometricSwitch.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setBiometricPreference(isChecked)
        }
        buttonUp.setOnClickListener {
            viewModel.deck.value.firstOrNull()?.let { restaurant ->
                viewModel.swipe(restaurant, SwipeDirection.UP)
            }
        }
        buttonDown.setOnClickListener {
            viewModel.deck.value.firstOrNull()?.let { restaurant ->
                viewModel.swipe(restaurant, SwipeDirection.DOWN)
            }
        }
        buttonLeft.setOnClickListener {
            viewModel.deck.value.firstOrNull()?.let { restaurant ->
                viewModel.swipe(restaurant, SwipeDirection.LEFT)
            }
        }
        buttonRight.setOnClickListener {
            viewModel.deck.value.firstOrNull()?.let { restaurant ->
                viewModel.swipe(restaurant, SwipeDirection.RIGHT)
            }
        }

        // Observe ViewModel LiveData/Flows
        lifecycleScope.launch {
            viewModel.sessionState.collect { sessionState ->
                sessionTextView.text = "Session: ${sessionState?.preferredName ?: "Logged Out"}"
                loginButton.isEnabled = sessionState == null
                logoutButton.isEnabled = sessionState != null
            }
        }
        lifecycleScope.launch {
            viewModel.requiredAuthMethod.collect { authMethod ->
                requiredAuthTextView.text = "Required Auth: $authMethod"
            }
        }
        lifecycleScope.launch {
            viewModel.isBiometricPreferenceEnabled.collect { isEnabled ->
                biometricSwitch.isChecked = isEnabled
            }
        }
        lifecycleScope.launch {
            viewModel.deck.collect { deck ->
                restaurantNameTextView.text = deck.firstOrNull()?.name ?: "No more restaurants!"
                // Enable/disable swipe buttons based on whether there's a restaurant
                val hasRestaurant = deck.firstOrNull() != null
                buttonUp.isEnabled = hasRestaurant
                buttonDown.isEnabled = hasRestaurant
                buttonLeft.isEnabled = hasRestaurant
                buttonRight.isEnabled = hasRestaurant
            }
        }

        // ShakeDetector setup
        shakeDetector.setOnShakeListener { viewModel.onShakeDetected() }
    }

    override fun onResume() {
        super.onResume()
        shakeDetector.start()
    }

    override fun onPause() {
        super.onPause()
        shakeDetector.stop()
>>>>>>> bfe1199 (Updated codes to match xml and not JC)
    }
}
