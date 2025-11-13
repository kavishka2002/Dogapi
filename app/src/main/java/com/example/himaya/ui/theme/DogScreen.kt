package com.example.himaya.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn // This can be removed
import androidx.compose.foundation.lazy.items // This can be removed
import androidx.compose.foundation.rememberScrollState // ✅ Import this
import androidx.compose.foundation.verticalScroll // ✅ Import this
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.himaya.viewmodel.DogViewModel

@Composable
fun DogScreen(viewModel: DogViewModel) {
    val uiState = viewModel.uiState.value

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator()
        } else if (uiState.error != null) {
            Text("Error: ${uiState.error}")
        } else if (uiState.imageUrls.isNotEmpty()) {
            // ✅ Replace LazyColumn with a scrollable Column
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()) // Makes the whole column scrollable if needed
                    .padding(16.dp), // Add padding around the whole column
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp) // Add space between cards
            ) {
                // ✅ Use a standard 'forEach' loop instead of 'items'
                uiState.imageUrls.forEach { imageUrl ->
                    DogImageCard(imageUrl = imageUrl)
                }
            }
        } else {
            Text("No images available")
        }
    }
}

@Composable
fun DogImageCard(imageUrl: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = "Dog image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(250.dp) // You might need to reduce this height
                .clip(RoundedCornerShape(16.dp))
        )
    }
}
