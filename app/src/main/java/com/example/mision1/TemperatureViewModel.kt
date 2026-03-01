package com.example.mision1

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.graphics.Color

class TemperatureViewModel : ViewModel() {

    private val _statusText = MutableLiveData<String>()
    val statusText: LiveData<String> get() = _statusText

    private val _statusColor = MutableLiveData<Int>()
    val statusColor: LiveData<Int> get() = _statusColor

    fun checkTemperature(tempStr: String) {
        val temp = tempStr.toIntOrNull()

        if (temp == null) {
            _statusText.value = "Ingresa un número válido"
            _statusColor.value = Color.GRAY
            return
        }

        if (temp <= 80) {
            _statusText.value = "Normal"
            _statusColor.value = Color.BLUE // Azul para Normal
        } else {
            _statusText.value = "Alerta: Sobrecalentamiento"
            _statusColor.value = Color.RED // Rojo para Alerta
        }
    }
}