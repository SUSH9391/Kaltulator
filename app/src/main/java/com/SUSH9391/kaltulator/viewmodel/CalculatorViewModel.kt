package com.SUSH9391.kaltulator.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.SUSH9391.kaltulator.engine.CalculatorEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CalculatorViewModel : ViewModel() {

    private val calculatorEngine = CalculatorEngine()

    private val _display = MutableStateFlow("0")
    val display: StateFlow<String> = _display

    fun onButtonPressed(button: String) {
        viewModelScope.launch {
            _display.value = calculatorEngine.processInput(button)
        }
    }

    fun onBackspace() {
        viewModelScope.launch {
            _display.value = calculatorEngine.backspace()
        }
    }
}
