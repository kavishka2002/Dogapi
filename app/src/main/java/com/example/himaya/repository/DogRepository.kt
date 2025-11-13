package com.example.himaya.repository

// Import the Retrofit instance you just created
import com.example.himaya.network.RetrofitInstance

class DogRepository {

    suspend fun getDogImages(): List<String> {
        // No more hardcoded data.
        // We now call the API through our Retrofit instance.
        // The .message part extracts the list of URL strings from the DogApiResponse object.
        return RetrofitInstance.api.getRandomDogImages().message
    }
}
