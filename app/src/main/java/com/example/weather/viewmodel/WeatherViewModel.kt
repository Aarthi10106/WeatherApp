package com.example.weather.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather.data.model.WeatherResponse
import com.example.weather.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class WeatherUiState {

    object Idle : WeatherUiState()

    object Loading : WeatherUiState()

    data class Success(
        val data: WeatherResponse
    ) : WeatherUiState()

    data class Error(
        val message: String
    ) : WeatherUiState()
}

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _uiState =
        MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)

    val uiState: StateFlow<WeatherUiState> = _uiState

    private val recentList = mutableListOf<String>()

    private val _recentSearches =
        MutableStateFlow<List<String>>(emptyList())

    val recentSearches: StateFlow<List<String>> = _recentSearches

    fun fetchWeather(city: String, apiKey: String) {

        val cleanCity = city.trim()

        if (cleanCity.isEmpty()) {
            _uiState.value = WeatherUiState.Error("City cannot be empty")
            return
        }

        if (cleanCity.length < 2) {
            _uiState.value = WeatherUiState.Error("Enter valid city name")
            return
        }

        viewModelScope.launch {

            try {

                _uiState.value = WeatherUiState.Loading

                val response = repository.getWeather(cleanCity, apiKey)

                if (!recentList.contains(cleanCity)) {
                    recentList.add(0, cleanCity)
                    _recentSearches.value = recentList.distinct()
                }

                _uiState.value = WeatherUiState.Success(response)

            } catch (_: java.net.UnknownHostException) {

                _uiState.value = WeatherUiState.Error("No internet connection")

            } catch (_: java.net.SocketTimeoutException) {

                _uiState.value = WeatherUiState.Error("Request timed out")

            } catch (_: Exception) {

                _uiState.value = WeatherUiState.Error("Something went wrong. Try again")
            }
        }
    }
}