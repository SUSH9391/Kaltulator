package com.SUSH9391.kaltulator.engine

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CalculatorEngineTest {

    private lateinit var engine: CalculatorEngine

    @Before
    fun setUp() {
        engine = CalculatorEngine()
    }

    @Test
    fun testAddition() {
        engine.processInput("3")
        engine.processInput("+")
        engine.processInput("5")
        engine.processInput("=")
        assertEquals("8", engine.processInput("="))
    }

    @Test
    fun testSubtraction() {
        engine.processInput("8")
        engine.processInput("-")
        engine.processInput("3")
        engine.processInput("=")
        assertEquals("5", engine.processInput("="))
    }

    @Test
    fun testMultiplication() {
        engine.processInput("3")
        engine.processInput("×")
        engine.processInput("5")
        engine.processInput("=")
        assertEquals("15", engine.processInput("="))
    }

    @Test
    fun testDivision() {
        engine.processInput("15")
        engine.processInput("÷")
        engine.processInput("5")
        engine.processInput("=")
        assertEquals("3", engine.processInput("="))
    }

    @Test
    fun testDivisionByZero() {
        engine.processInput("15")
        engine.processInput("÷")
        engine.processInput("0")
        assertEquals("Error", engine.processInput("="))
    }

    @Test
    fun testPercent() {
        engine.processInput("150")
        engine.processInput("%")
        assertEquals("1.5", engine.processInput("="))
    }

    @Test
    fun testNegate() {
        engine.processInput("5")
        engine.processInput("±")
        assertEquals("-5", engine.processInput("="))
        engine.processInput("±")
        assertEquals("5", engine.processInput("="))
    }

    @Test
    fun testDecimal() {
        engine.processInput("3")
        engine.processInput(".")
        engine.processInput("1")
        engine.processInput("4")
        assertEquals("3.14", engine.processInput("="))
    }

    @Test
    fun testBackspace() {
        engine.processInput("1")
        engine.processInput("2")
        engine.processInput("3")
        engine.backspace()
        assertEquals("12", engine.processInput("="))
        engine.backspace()
        assertEquals("1", engine.processInput("="))
        engine.backspace()
        assertEquals("0", engine.processInput("="))
    }

    @Test
    fun testClear() {
        engine.processInput("1")
        engine.processInput("2")
        engine.processInput("AC")
        assertEquals("0", engine.processInput("="))
    }

    @Test
    fun testChaining() {
        engine.processInput("3")
        engine.processInput("+")
        engine.processInput("5")
        engine.processInput("×")
        engine.processInput("2")
        engine.processInput("=")
        assertEquals("13", engine.processInput("="))
    }

    @Test
    fun testScientificSin() {
        engine.processInput("90")
        engine.processInput("sin")
        assertEquals("1.0", engine.processInput("="))
    }

    @Test
    fun testScientificCos() {
        engine.processInput("0")
        engine.processInput("cos")
        assertEquals("1.0", engine.processInput("="))
    }

    @Test
    fun testScientificTan() {
        engine.processInput("45")
        engine.processInput("tan")
        assertEquals("1.0", engine.processInput("="))
    }

    @Test
    fun testScientificLn() {
        engine.processInput("1")
        engine.processInput("ln")
        assertEquals("0.0", engine.processInput("="))
    }

    @Test
    fun testScientificLog() {
        engine.processInput("100")
        engine.processInput("log")
        assertEquals("2.0", engine.processInput("="))
    }

    @Test
    fun testScientificSquare() {
        engine.processInput("4")
        engine.processInput("x²")
        assertEquals("16", engine.processInput("="))
    }

    @Test
    fun testScientificPower() {
        engine.processInput("2")
        engine.processInput("xʸ")
        engine.processInput("3")
        engine.processInput("=")
        assertEquals("8", engine.processInput("="))
    }

    @Test
    fun testScientificSqrt() {
        engine.processInput("16")
        engine.processInput("√")
        assertEquals("4.0", engine.processInput("="))
    }

    @Test
    fun testScientificFactorial() {
        engine.processInput("5")
        engine.processInput("!")
        assertEquals("120", engine.processInput("="))
    }

}
