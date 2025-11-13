package com.example.himaya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.himaya.repository.DogRepository
// ✅ Make sure DogScreen is imported
import com.example.himaya.ui.theme.DogScreen
// ✅ Make sure your theme is imported
import com.example.himaya.ui.theme.HimayaTheme
import com.example.himaya.viewmodel.DogViewModel
import com.example.himaya.viewmodel.DogViewModelFactory

class MainActivity : ComponentActivity() {
    // 1. Create an instance of the repository
    private val dogRepository = DogRepository()

    // 2. Create the factory, passing the repository to it
    private val dogViewModelFactory = DogViewModelFactory(dogRepository)

    // 3. Use the factory to create the ViewModel
    private val dogViewModel: DogViewModel by viewModels { dogViewModelFactory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // ✅ Uncommented the theme wrapper
            HimayaTheme {
                // ✅ Uncommented the DogScreen call and passed the viewModel
                DogScreen(viewModel = dogViewModel)
            }
        }
    }
}
