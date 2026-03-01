package com.example.mision1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val viewModel: TemperatureViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val etTemperature = findViewById<EditText>(R.id.etTemperature)
        val btnVerify = findViewById<Button>(R.id.btnVerif)
        val tvStatu = findViewById<TextView>(R.id.tvStatu)

        viewModel.statusText.observe(this) { text ->
            tvStatu.text = text
        }

        viewModel.statusColor.observe(this) { color ->
            tvStatu.setTextColor(color)
        }

        btnVerify.setOnClickListener {
            val input = etTemperature.text.toString()
            viewModel.checkTemperature(input)
        }
    }
}