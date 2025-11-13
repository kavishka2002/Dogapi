package com.example.himaya.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.himaya.repository.DogRepository

class DogViewModelFactory(private val dogRepository: DogRepository) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Check if the requested ViewModel class is DogViewModel
        if (modelClass.isAssignableFrom(DogViewModel::class.java)) {
            // If it is, create and return an instance of DogViewModel, passing the repository
            @Suppress("UNCHECKED_CAST")
            return DogViewModel(dogRepository) as T
        }
        // If it's not the class we know how to create, throw an exception
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
