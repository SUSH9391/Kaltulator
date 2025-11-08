package com.SUSH9391.kaltulator

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.SUSH9391.kaltulator.ui.theme.MyCalculatorTheme
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CalculatorUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp() {
        composeTestRule.setContent {
            MyCalculatorTheme {
                // The app content is already set in MainActivity
            }
        }
    }

    @Test
    fun testAddition() {
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("=").performClick()
        composeTestRule.onNodeWithText("8").assertIsDisplayed()
    }

    @Test
    fun testSubtraction() {
        composeTestRule.onNodeWithText("8").performClick()
        composeTestRule.onNodeWithText("-").performClick()
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("=").performClick()
        composeTestRule.onNodeWithText("5").assertIsDisplayed()
    }

    @Test
    fun testMultiplication() {
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("×").performClick()
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("=").performClick()
        composeTestRule.onNodeWithText("15").assertIsDisplayed()
    }

    @Test
    fun testDivision() {
        composeTestRule.onNodeWithText("15").performClick()
        composeTestRule.onNodeWithText("÷").performClick()
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("=").performClick()
        composeTestRule.onNodeWithText("3").assertIsDisplayed()
    }

    @Test
    fun testBackspace() {
        composeTestRule.onNodeWithText("1").performClick()
        composeTestRule.onNodeWithText("2").performClick()
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("⌫").performClick()
        composeTestRule.onNodeWithText("12").assertIsDisplayed()
    }
}
