package com.example.weather.repository

import com.example.weather.data.api.RetrofitInstance
import com.example.weather.data.model.WeatherResponse

class WeatherRepository {

    suspend fun getWeather(city: String, apiKey: String): WeatherResponse {
        return RetrofitInstance.api.getWeather(city, apiKey)
    }
}