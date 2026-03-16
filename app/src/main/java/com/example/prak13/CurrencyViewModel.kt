package com.example.prak13

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.random.Random

class CurrencyViewModel : ViewModel() {

    private val _usdRate = MutableStateFlow(0.0)

    val usdRate: StateFlow<Double> = _usdRate.asStateFlow()

    init {
        startRateGeneration()
        generateNewRate()
    }

    private fun startRateGeneration() {
        viewModelScope.launch {
            while (true) {
                // Ждем 5 секунд
                delay(5000)
                // Генерируем новое значение
                generateNewRate()
            }
        }
    }


    fun generateNewRate() {
        // Генерируем случайное число от 70.0 до 110.0
        val newRate = 70.0 + Random.nextDouble() * 40.0
        // Обновляем значение в StateFlow
        _usdRate.value = newRate
    }
}