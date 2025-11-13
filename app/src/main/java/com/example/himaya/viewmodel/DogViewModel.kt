package com.example.himaya.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.himaya.repository.DogRepository
import kotlinx.coroutines.Dispatchers // ✅ Import Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext // ✅ Import withContext

// Your UiState should ideally handle an error state
data class DogUiState(
    val imageUrls: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null // To display network errors
)

class DogViewModel(private val dogRepository: DogRepository) : ViewModel() {

    private val _uiState = mutableStateOf(DogUiState())
    val uiState: State<DogUiState> = _uiState

    init {
        fetchDogImages()
    }

    private fun fetchDogImages() {
        _uiState.value = DogUiState(isLoading = true)
        Log.d("DogViewModel", "Starting API fetch...")

        // Use viewModelScope to launch a coroutine
        viewModelScope.launch {
            try {
                // ✅ Switch to the I/O dispatcher for the network call
                val images = withContext(Dispatchers.IO) {
                    dogRepository.getDogImages()
                }

                // Log success and update the UI state on the main thread
                Log.d("DogViewModel", "API fetch successful. Received ${images.size} images.")
                _uiState.value = DogUiState(imageUrls = images, isLoading = false)

            } catch (e: Exception) {
                // ✅ If an error occurs (e.g., no internet), log it
                Log.e("DogViewModel", "API fetch failed", e)
                // Update the UI state to show an error message
                _uiState.value = DogUiState(isLoading = false, error = "Failed to load images. Please check your connection.")
            }
        }
    }
}
