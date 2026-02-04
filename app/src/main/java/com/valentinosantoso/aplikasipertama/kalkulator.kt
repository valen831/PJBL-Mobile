package com.valentinosantoso.aplikasipertama

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class KalkulatorActivity : AppCompatActivity() {

    private lateinit var tvExpression: TextView
    private lateinit var tvResult: TextView

    private var currentNumber = ""
    private var firstNumber = 0.0
    private var operator = ""
    private var isNewOperation = true

    private val decimalFormat = DecimalFormat("#.##########")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kalkulator)

        init()
        setupNumberButtons()
        setupOperatorButtons()
        setupFunctionButtons()
    }

    private fun init() {
        tvExpression = findViewById(R.id.tvExpression)
        tvResult = findViewById(R.id.tvResult)
    }

    private fun setupNumberButtons() {
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                val number = (it as Button).text.toString()
                onNumberClick(number)
            }
        }

        // Dot button
        findViewById<Button>(R.id.btnDot).setOnClickListener {
            onDotClick()
        }
    }

    private fun setupOperatorButtons() {
        findViewById<Button>(R.id.btnPlus).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("÷") }
        findViewById<Button>(R.id.btnPercent).setOnClickListener { onPercentClick() }
    }

    private fun setupFunctionButtons() {
        findViewById<Button>(R.id.btnClear).setOnClickListener { onClearClick() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { onDeleteClick() }
        findViewById<Button>(R.id.btnEquals).setOnClickListener { onEqualsClick() }
    }

    private fun onNumberClick(number: String) {
        if (isNewOperation) {
            currentNumber = number
            isNewOperation = false
        } else {
            currentNumber += number
        }
        updateDisplay()
    }

    private fun onDotClick() {
        if (isNewOperation) {
            currentNumber = "0."
            isNewOperation = false
        } else if (!currentNumber.contains(".")) {
            currentNumber += if (currentNumber.isEmpty()) "0." else "."
        }
        updateDisplay()
    }

    private fun onOperatorClick(op: String) {
        if (currentNumber.isNotEmpty()) {
            if (operator.isNotEmpty()) {
                // Hitung hasil sebelumnya jika ada operator yang pending
                onEqualsClick()
            }

            // Simpan angka pertama sebagai Double, bukan string terformat
            firstNumber = currentNumber.toDoubleOrNull() ?: 0.0
            operator = op
            tvExpression.text = "${formatNumber(firstNumber)} $operator"
            isNewOperation = true
        } else if (operator.isNotEmpty()) {
            // Jika user mengganti operator tanpa memasukkan angka baru
            operator = op
            tvExpression.text = "${formatNumber(firstNumber)} $operator"
        }
    }

    private fun onPercentClick() {
        if (currentNumber.isNotEmpty()) {
            val number = currentNumber.toDoubleOrNull() ?: 0.0
            val result = number / 100

            // Simpan sebagai raw number, bukan string terformat
            currentNumber = result.toString()
            tvResult.text = formatNumber(result)
        }
    }

    private fun onEqualsClick() {
        if (operator.isNotEmpty() && currentNumber.isNotEmpty()) {
            val secondNumber = currentNumber.toDoubleOrNull() ?: 0.0
            val result = calculate(firstNumber, secondNumber, operator)

            if (result != null) {
                tvExpression.text = "${formatNumber(firstNumber)} $operator ${formatNumber(secondNumber)} ="
                tvResult.text = formatNumber(result)

                // PERBAIKAN UTAMA: Simpan sebagai raw number untuk perhitungan berikutnya
                currentNumber = result.toString()
                firstNumber = result
                operator = ""
                isNewOperation = true
            }
        }
    }

    private fun calculate(num1: Double, num2: Double, op: String): Double? {
        return try {
            when (op) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "×" -> num1 * num2
                "÷" -> {
                    if (num2 == 0.0) {
                        Toast.makeText(this, "Tidak bisa dibagi dengan 0", Toast.LENGTH_SHORT).show()
                        null
                    } else {
                        num1 / num2
                    }
                }
                else -> null
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            null
        }
    }

    private fun onClearClick() {
        currentNumber = ""
        firstNumber = 0.0
        operator = ""
        isNewOperation = true
        tvExpression.text = ""
        tvResult.text = "0"
    }

    private fun onDeleteClick() {
        if (currentNumber.isNotEmpty()) {
            currentNumber = currentNumber.dropLast(1)
            updateDisplay()
        }
    }

    private fun updateDisplay() {
        if (currentNumber.isEmpty()) {
            tvResult.text = "0"
        } else {
            // Coba parse dan format untuk tampilan yang lebih baik
            val num = currentNumber.toDoubleOrNull()
            tvResult.text = if (num != null) {
                formatNumber(num)
            } else {
                currentNumber
            }
        }
    }

    private fun formatNumber(number: Double): String {
        // Hilangkan trailing zeros dan decimal point jika tidak perlu
        return if (number % 1.0 == 0.0) {
            number.toLong().toString()
        } else {
            decimalFormat.format(number)
        }
    }
}