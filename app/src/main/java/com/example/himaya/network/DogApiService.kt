package com.example.himaya.network

import retrofit2.http.GET

// This data class MUST match the JSON response from the API.
// The Dog CEO API returns an object like: {"message": ["url1", "url2",...], "status": "success"}
data class DogApiResponse(
    val message: List<String>,
    val status: String
)

interface DogApiService {
    // Defines a GET request to the "api/breeds/image/random/10" endpoint.
    // The full URL will be constructed by Retrofit.
    @GET("api/breeds/image/random/10")
    suspend fun getRandomDogImages(): DogApiResponse
}
