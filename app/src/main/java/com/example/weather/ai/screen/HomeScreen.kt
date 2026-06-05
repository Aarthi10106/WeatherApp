package com.example.weather.ai.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weather.viewmodel.WeatherViewModel
import com.example.weather.viewmodel.WeatherUiState
import com.example.weather.ai.components.SearchBar
import com.example.weather.ai.components.WeatherInfoBox
import com.example.weather.ai.components.WeatherBackground

@Composable
fun HomeScreen(vm: WeatherViewModel = viewModel()) {

    var city by remember { mutableStateOf("") }

    val uiState by vm.uiState.collectAsState()
    val recent by vm.recentSearches.collectAsState()

    WeatherBackground {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(40.dp))

            Text(
                text = "WeatherApp",
                fontSize = 30.sp,
                color = Color(0xFFFFD54F)
            )

            Spacer(Modifier.height(18.dp))

            SearchBar(
                city = city,
                onCityChange = { city = it },
                onSearch = {
                    vm.fetchWeather(
                        city,
                        "5aaf2525850fe2686b9a5eceef4fe099"
                    )
                }
            )

            Spacer(Modifier.height(20.dp))

            when (uiState) {

                is WeatherUiState.Idle -> {
                    Text(
                        text = "Search a city to get weather",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                }

                is WeatherUiState.Loading -> {
                    Text(
                        text = "Loading...",
                        color = Color.White,
                        fontSize = 18.sp
                    )
                }

                is WeatherUiState.Error -> {
                    Text(
                        text = (uiState as WeatherUiState.Error).message,
                        color = Color.Red,
                        fontSize = 16.sp
                    )
                }

                is WeatherUiState.Success -> {
                    val data = (uiState as WeatherUiState.Success).data

                    WeatherInfoBox("Temperature", "${data.main.temp}°C")
                    Spacer(Modifier.height(10.dp))

                    WeatherInfoBox("Humidity", "${data.main.humidity}%")
                    Spacer(Modifier.height(10.dp))

                    WeatherInfoBox("Condition", data.weather[0].main)
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "Recent Searches",
                fontSize = 20.sp,
                color = Color(0xFFFFD54F)
            )

            Spacer(Modifier.height(10.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(recent) { item ->

                    Text(
                        text = item,
                        fontSize = 18.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable {
                                city = item
                                vm.fetchWeather(
                                    item,
                                    "5aaf2525850fe2686b9a5eceef4fe099"
                                )
                            }
                    )
                }
            }
        }
    }
}