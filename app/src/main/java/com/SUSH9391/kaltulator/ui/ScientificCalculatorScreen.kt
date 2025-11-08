package com.SUSH9391.kaltulator.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.SUSH9391.kaltulator.R
import com.SUSH9391.kaltulator.ui.components.CalculatorButton
import com.SUSH9391.kaltulator.ui.theme.MyCalculatorTheme

@Composable
fun ScientificCalculatorScreen(
    display: String,
    onButtonPressed: (String) -> Unit,
    onBackspace: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = display,
            style = MaterialTheme.typography.displayLarge.copy(fontSize = 48.sp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            textAlign = TextAlign.End
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val scientificButtons = listOf(
                listOf("(", ")", "sin", "cos", "tan"),
                listOf("x²", "xʸ", "√", "ln", "log"),
                listOf("!", "π", "e", "Rad", "Deg")
            )

            val standardButtons = listOf(
                listOf("AC", "±", "%", "÷"),
                listOf("7", "8", "9", "×"),
                listOf("4", "5", "6", "-"),
                listOf("1", "2", "3", "+"),
                listOf("0", ".", "=", "⌫")
            )

            // Scientific Buttons
            Column(modifier = Modifier.weight(1f)) {
                scientificButtons.forEach { row ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        row.forEach { buttonText ->
                            CalculatorButton(
                                text = buttonText,
                                onClick = { onButtonPressed(buttonText) },
                                modifier = Modifier.weight(1f),
                                shape = MaterialTheme.shapes.large,
                                backgroundColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            // Standard Buttons
            Column(modifier = Modifier.weight(1f)) {
                standardButtons.forEach { row ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        row.forEach { buttonText ->
                            val isDigit = buttonText in "0".."9" || buttonText == "."
                            val isOperator = buttonText in listOf("÷", "×", "-", "+", "=")
                            
                            val contentDescription = when(buttonText) {
                                "AC" -> stringResource(id = R.string.cd_clear)
                                "±" -> stringResource(id = R.string.cd_negate)
                                "⌫" -> stringResource(id = R.string.cd_backspace)
                                else -> null
                            }

                            val shape = if (buttonText == "0") RoundedCornerShape(50) else MaterialTheme.shapes.extraLarge
                            val modifier = Modifier.weight(if (buttonText == "0") 2f else 1f)

                            val backgroundColor = when {
                                isOperator -> MaterialTheme.colorScheme.primary
                                isDigit -> MaterialTheme.colorScheme.surface
                                else -> MaterialTheme.colorScheme.secondaryContainer
                            }

                            val contentColor = when {
                                isOperator -> MaterialTheme.colorScheme.onPrimary
                                isDigit -> MaterialTheme.colorScheme.onSurface
                                else -> MaterialTheme.colorScheme.onSecondaryContainer
                            }

                            CalculatorButton(
                                text = buttonText,
                                onClick = { 
                                    if (buttonText == "⌫") onBackspace() 
                                    else onButtonPressed(buttonText) 
                                },
                                modifier = modifier,
                                shape = shape,
                                backgroundColor = backgroundColor,
                                contentColor = contentColor,
                                contentDescription = contentDescription
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=1280dp,height=800dp,dpi=240")
@Composable
fun LandscapePreview() {
    MyCalculatorTheme {
        ScientificCalculatorScreen(display = "0", onButtonPressed = {}, onBackspace = {})
    }
}
