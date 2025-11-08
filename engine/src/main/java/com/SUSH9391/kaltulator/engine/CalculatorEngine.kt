package com.SUSH9391.kaltulator.engine

import java.math.BigDecimal
import java.math.MathContext
import kotlin.math.*

class CalculatorEngine {

    private var displayValue = "0"
    private var currentInput = ""
    private var previousValue: BigDecimal? = null
    private var currentOperator: String? = null
    private var waitingForNewOperand = true
    private var isDegrees = true

    private val mc = MathContext.DECIMAL128

    fun processInput(button: String): String {
        when {
            button.matches(Regex("[0-9]")) -> appendDigit(button)
            button == "." -> appendDecimal()
            button in setOf("+", "-", "×", "÷") -> setOperator(button)
            button == "=" -> calculate()
            button == "AC" -> clear()
            button == "±" -> negate()
            button == "%" -> percent()
            else -> processScientificInput(button)
        }
        return displayValue
    }

    private fun processScientificInput(button: String) {
        val value = currentInput.toBigDecimalOrNull() ?: return

        val result = when (button) {
            "sin" -> if(isDegrees) sin(Math.toRadians(value.toDouble())) else sin(value.toDouble())
            "cos" -> if(isDegrees) cos(Math.toRadians(value.toDouble())) else cos(value.toDouble())
            "tan" -> if(isDegrees) tan(Math.toRadians(value.toDouble())) else tan(value.toDouble())
            "ln" -> ln(value.toDouble())
            "log" -> log10(value.toDouble())
            "x²" -> value.pow(2, mc)
            "xʸ" -> {
                previousValue = value
                currentOperator = "^"
                waitingForNewOperand = true
                return
            }
            "√" -> sqrt(value.toDouble())
            "!" -> factorial(value)
            "π" -> PI
            "e" -> E
            "Rad" -> {
                isDegrees = false
                return
            }
            "Deg" -> {
                isDegrees = true
                return
            }
            "(" -> {
                // To be implemented
                return
            }
            ")" -> {
                // To be implemented
                return
            }
            else -> return
        }

        displayValue = result.toString()
        currentInput = displayValue
        waitingForNewOperand = true
    }

    fun backspace(): String {
        if (currentInput.isNotEmpty()) {
            currentInput = currentInput.dropLast(1)
            if (currentInput.isEmpty()) {
                currentInput = "0"
                waitingForNewOperand = true
            }
            displayValue = currentInput
        } else if (!waitingForNewOperand) {
             currentInput = "0"
             waitingForNewOperand = true
             displayValue = currentInput
        }
        return displayValue
    }

    private fun appendDigit(digit: String) {
        if (waitingForNewOperand) {
            currentInput = digit
            waitingForNewOperand = false
        } else {
            if (currentInput == "0") {
                currentInput = digit
            } else {
                currentInput += digit
            }
        }
        displayValue = currentInput
    }

    private fun appendDecimal() {
        if (waitingForNewOperand) {
            currentInput = "0."
            waitingForNewOperand = false
        } else if ("." !in currentInput) {
            currentInput += "."
        }
        displayValue = currentInput
    }

    private fun setOperator(op: String) {
        if (!waitingForNewOperand) {
            calculate()
        }
        previousValue = BigDecimal(displayValue)
        currentOperator = op
        waitingForNewOperand = true
    }

    private fun calculate() {
        if (currentOperator == null || waitingForNewOperand) return

        val currentValue = BigDecimal(currentInput)
        val result = when (currentOperator) {
            "+" -> previousValue?.add(currentValue, mc)
            "-" -> previousValue?.subtract(currentValue, mc)
            "×" -> previousValue?.multiply(currentValue, mc)
            "÷" -> {
                if (currentValue.compareTo(BigDecimal.ZERO) == 0) {
                    displayValue = "Error"
                    return
                }
                previousValue?.divide(currentValue, mc)
            }
            "^" -> previousValue?.pow(currentValue.toInt(), mc)
            else -> currentValue
        }

        displayValue = result?.stripTrailingZeros()?.toPlainString() ?: "Error"
        currentInput = displayValue
        previousValue = result
        waitingForNewOperand = true
    }

    private fun clear() {
        displayValue = "0"
        currentInput = ""
        previousValue = null
        currentOperator = null
        waitingForNewOperand = true
    }

    private fun negate() {
        if (displayValue != "0" && displayValue != "Error") {
            displayValue = if (displayValue.startsWith("-")) {
                displayValue.substring(1)
            } else {
                "-$displayValue"
            }
            currentInput = displayValue
        }
    }

    private fun percent() {
        if (displayValue != "Error") {
            val value = BigDecimal(displayValue)
            displayValue = value.divide(BigDecimal(100), mc).toPlainString()
            currentInput = displayValue
        }
    }

    private fun factorial(n: BigDecimal): BigDecimal {
        if (n < BigDecimal.ZERO) return BigDecimal.ZERO // Or throw an exception
        var result = BigDecimal.ONE
        var i = BigDecimal.ONE
        while (i <= n) {
            result = result.multiply(i, mc)
            i = i.add(BigDecimal.ONE)
        }
        return result
    }
}
