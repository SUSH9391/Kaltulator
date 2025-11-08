package com.SUSH9391.kaltulator

import java.math.BigDecimal
import java.math.MathContext
import java.util.ArrayDeque
import kotlin.math.round

object Calculator {
    private val mc = MathContext.DECIMAL128

    // tokenizes input like "12.3+4×5-6/2"
    fun tokenize(expression: String): List<String> {
        val tokens = mutableListOf<String>()
        var i = 0
        while (i < expression.length) {
            val ch = expression[i]
            when {
                ch.isWhitespace() -> i++
                ch.isDigit() || ch == '.' -> {
                    val sb = StringBuilder()
                    while (i < expression.length && (expression[i].isDigit() || expression[i] == '.')) {
                        sb.append(expression[i++])
                    }
                    tokens.add(sb.toString())
                }
                ch == '+' || ch == '-' || ch == '×' || ch == '*' || ch == '/' || ch == '÷' || ch == '%' -> {
                    tokens.add(ch.toString())
                    i++
                }
                else -> {
                    // ignore unknown characters
                    i++
                }
            }
        }
        return tokens
    }

    // precedence
    private fun precedence(op: String): Int {
        return when (op) {
            "+", "-" -> 1
            "*", "×", "/", "÷", "%" -> 2
            else -> 0
        }
    }

    // convert to Reverse Polish Notation (shunting-yard)
    fun toRPN(tokens: List<String>): List<String> {
        val output = mutableListOf<String>()
        val ops = ArrayDeque<String>()
        for (t in tokens) {
            if (t.matches(Regex("^\\d+(\\.\\d+)?$"))) {
                output.add(t)
            } else {
                while (ops.isNotEmpty() && precedence(ops.peek()) >= precedence(t)) {
                    output.add(ops.pop())
                }
                ops.push(t)
            }
        }
        while (ops.isNotEmpty()) output.add(ops.pop())
        return output
    }

    // evaluate RPN
    fun evalRPN(rpn: List<String>): BigDecimal {
        val stack = ArrayDeque<BigDecimal>()
        for (t in rpn) {
            if (t.matches(Regex("^\\d+(\\.\\d+)?$"))) {
                stack.push(BigDecimal(t, mc))
            } else {
                if (stack.size < 2) throw IllegalArgumentException("Invalid expression")
                val b = stack.pop()
                val a = stack.pop()
                val res = when (t) {
                    "+", "+" -> a.add(b, mc)
                    "-", "-" -> a.subtract(b, mc)
                    "×", "*" -> a.multiply(b, mc)
                    "/", "÷" -> {
                        if (b.compareTo(BigDecimal.ZERO) == 0) throw ArithmeticException("Division by zero")
                        a.divide(b, mc)
                    }
                    "%" -> {
                        // a % b
                        a.remainder(b, mc)
                    }
                    else -> throw IllegalArgumentException("Unknown operator $t")
                }
                stack.push(res)
            }
        }
        if (stack.size != 1) throw IllegalArgumentException("Invalid expression")
        return stack.pop()
    }

    // top-level evaluate
    fun evaluate(expression: String): String {
        val cleaned = expression.replace(Regex("[^0-9.+\\-×*/÷%]"), "")
        val tokens = tokenize(cleaned)
        if (tokens.isEmpty()) return "0"
        val rpn = toRPN(tokens)
        val result = evalRPN(rpn)
        // strip trailing zeros and use plain string
        return result.stripTrailingZeros().toPlainString()
    }
}
