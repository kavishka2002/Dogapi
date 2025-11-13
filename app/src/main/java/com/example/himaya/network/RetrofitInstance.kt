package com.example.himaya.network


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    // The base URL for the Dog CEO API.
    private const val BASE_URL = "https://dog.ceo/"

    // Lazy-initialized Retrofit instance. It's created only when first accessed.
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            // Use Gson to parse the JSON response into our DogApiResponse data class.
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Lazy-initialized API service instance.
    val api: DogApiService by lazy {
        retrofit.create(DogApiService::class.java)
    }
}
