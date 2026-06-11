package com.example.calculatorapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private var currentInput = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var waitingForSecondNumber = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvResult = findViewById(R.id.tvResult)


        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                numberPressed(it.tag.toString())
            }
        }


        findViewById<Button>(R.id.btnAdd).setOnClickListener { operatorPressed("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { operatorPressed("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { operatorPressed("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { operatorPressed("÷") }
        findViewById<Button>(R.id.btnPercent).setOnClickListener { operatorPressed("%") }


        findViewById<Button>(R.id.btnDecimal).setOnClickListener { decimalPressed() }
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculate() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
        findViewById<Button>(R.id.btnBackspace).setOnClickListener { backspace() }
    }

    private fun numberPressed(number: String) {
        if (waitingForSecondNumber) {
            currentInput = number
            waitingForSecondNumber = false
        } else {
            if (currentInput == "0") currentInput = number
            else currentInput += number
        }
        updateDisplay()
    }

    private fun operatorPressed(op: String) {
        if (currentInput.isNotEmpty()) {
            firstNumber = currentInput.toDouble()
            operator = op
            waitingForSecondNumber = true
        }
    }

    private fun decimalPressed() {
        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) currentInput = "0."
            else currentInput += "."
            updateDisplay()
        }
    }

    private fun calculate() {
        if (currentInput.isNotEmpty() && operator.isNotEmpty()) {
            val secondNumber = currentInput.toDouble()
            val result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "×" -> firstNumber * secondNumber
                "÷" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                "%" -> (firstNumber * secondNumber) / 100
                else -> 0.0
            }

            currentInput = if (result.isNaN()) "Error" else formatResult(result)
            operator = ""
            waitingForSecondNumber = false
            updateDisplay()
        }
    }

    private fun clear() {
        currentInput = ""
        operator = ""
        firstNumber = 0.0
        waitingForSecondNumber = false
        tvResult.text = "0"
    }

    private fun backspace() {
        if (currentInput.isNotEmpty()) {
            currentInput = currentInput.dropLast(1)
            if (currentInput.isEmpty()) currentInput = "0"
            updateDisplay()
        }
    }

    private fun updateDisplay() {
        tvResult.text = if (currentInput.isEmpty()) "0" else currentInput
    }

    private fun formatResult(result: Double): String {
        return if (result == result.toLong().toDouble()) {
            result.toLong().toString()
        } else {
            DecimalFormat("#.########").format(result)
        }
    }
}