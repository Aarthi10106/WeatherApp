package com.example.weather.ai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun WeatherCard(
    city: String,
    temp: String,
    humidity: String,
    condition: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.15f)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = city,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = temp,
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFFFFD54F) // yellow highlight
            )

            Text(
                text = humidity,
                color = Color(0xFFB3E5FC) // light blue
            )

            Text(
                text = condition,
                color = Color(0xFFB2FF59) // green highlight
            )
        }
    }
}