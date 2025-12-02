package com.valentinosantoso.aplikasipertama

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class KonversiSuhuActivity : AppCompatActivity() {

    private lateinit var etInputSuhu: EditText
    private lateinit var spinnerDari: Spinner
    private lateinit var spinnerKe: Spinner
    private lateinit var tvHasil: TextView
    private lateinit var tvFormula: TextView

    private val decimalFormat = DecimalFormat("#.##")
    private val skalaSuhu = arrayOf("Celcius", "Fahrenheit", "Kelvin")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_konversi_suhu)

        initViews()
        setupSpinners()
        setupListeners()
    }

    private fun initViews() {
        etInputSuhu = findViewById(R.id.etInputSuhu)
        spinnerDari = findViewById(R.id.spinnerDari)
        spinnerKe = findViewById(R.id.spinnerKe)
        tvHasil = findViewById(R.id.tvHasil)
        tvFormula = findViewById(R.id.tvFormula)
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, skalaSuhu)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerDari.adapter = adapter
        spinnerKe.adapter = adapter

        // Set default: Celcius ke Fahrenheit
        spinnerDari.setSelection(0)
        spinnerKe.setSelection(1)
    }

    private fun setupListeners() {
        // TextWatcher untuk input suhu
        etInputSuhu.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                konversiSuhu()
            }
        })

        // Listener untuk spinner
        val spinnerListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                konversiSuhu()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerDari.onItemSelectedListener = spinnerListener
        spinnerKe.onItemSelectedListener = spinnerListener
    }

    private fun konversiSuhu() {
        val inputText = etInputSuhu.text.toString()

        if (inputText.isEmpty()) {
            tvHasil.text = "0"
            tvFormula.text = ""
            return
        }

        val inputSuhu = inputText.toDoubleOrNull() ?: return
        val dari = spinnerDari.selectedItem.toString()
        val ke = spinnerKe.selectedItem.toString()

        val hasil = when {
            dari == ke -> inputSuhu

            // Dari Celcius
            dari == "Celcius" && ke == "Fahrenheit" -> celciusToFahrenheit(inputSuhu)
            dari == "Celcius" && ke == "Kelvin" -> celciusToKelvin(inputSuhu)

            // Dari Fahrenheit
            dari == "Fahrenheit" && ke == "Celcius" -> fahrenheitToCelcius(inputSuhu)
            dari == "Fahrenheit" && ke == "Kelvin" -> fahrenheitToKelvin(inputSuhu)

            // Dari Kelvin
            dari == "Kelvin" && ke == "Celcius" -> kelvinToCelcius(inputSuhu)
            dari == "Kelvin" && ke == "Fahrenheit" -> kelvinToFahrenheit(inputSuhu)

            else -> 0.0
        }

        tvHasil.text = "${decimalFormat.format(hasil)}° ${getSimbol(ke)}"
        tvFormula.text = getFormula(dari, ke)
    }

    // Konversi dari Celcius
    private fun celciusToFahrenheit(celcius: Double): Double = (celcius * 9/5) + 32
    private fun celciusToKelvin(celcius: Double): Double = celcius + 273.15

    // Konversi dari Fahrenheit
    private fun fahrenheitToCelcius(fahrenheit: Double): Double = (fahrenheit - 32) * 5/9
    private fun fahrenheitToKelvin(fahrenheit: Double): Double = (fahrenheit - 32) * 5/9 + 273.15

    // Konversi dari Kelvin
    private fun kelvinToCelcius(kelvin: Double): Double = kelvin - 273.15
    private fun kelvinToFahrenheit(kelvin: Double): Double = (kelvin - 273.15) * 9/5 + 32

    private fun getSimbol(skala: String): String {
        return when (skala) {
            "Celcius" -> "C"
            "Fahrenheit" -> "F"
            "Kelvin" -> "K"
            else -> ""
        }
    }

    private fun getFormula(dari: String, ke: String): String {
        return when {
            dari == ke -> "Skala sama"
            dari == "Celcius" && ke == "Fahrenheit" -> "°F = (°C × 9/5) + 32"
            dari == "Celcius" && ke == "Kelvin" -> "K = °C + 273.15"
            dari == "Fahrenheit" && ke == "Celcius" -> "°C = (°F - 32) × 5/9"
            dari == "Fahrenheit" && ke == "Kelvin" -> "K = (°F - 32) × 5/9 + 273.15"
            dari == "Kelvin" && ke == "Celcius" -> "°C = K - 273.15"
            dari == "Kelvin" && ke == "Fahrenheit" -> "°F = (K - 273.15) × 9/5 + 32"
            else -> ""
        }
    }
}