package com.editsubscriptiontest.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.editsubscriptiontest.ui.theme.BorderMedium
import com.editsubscriptiontest.ui.theme.Neutral10
import com.editsubscriptiontest.ui.theme.Neutral100
import com.editsubscriptiontest.ui.theme.Primary60
import com.editsubscriptiontest.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmountInputBottomSheet(
    isVisible: Boolean,
    onDismiss: () -> Unit,
    onAmountChanged: (String) -> Unit,
    currentAmount: String = "$0"
) {
    if (isVisible) {
        var amount by remember { mutableStateOf(formatAmount(currentAmount)) }

        ModalBottomSheet(
            onDismissRequest = onDismiss,
            containerColor = Neutral10,
            contentColor = Neutral100
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 16.dp, 16.dp, 16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Amount",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Neutral100,
                        modifier = Modifier.weight(1f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    TextButton(
                        onClick = {
                            onAmountChanged(formatAmount(amount))
                            onDismiss()
                        }
                    ) {
                        Text(
                            text = "Done",
                            style = MaterialTheme.typography.labelLarge,
                            color = Primary60
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Amount Input Field
                OutlinedTextField(
                    value = formatAmount(amount),
                    onValueChange = { },
                    readOnly = true,
                    leadingIcon = {
                        Image(
                            painter = painterResource(id = R.drawable.ic_dollar),
                            contentDescription = "Dollar sign",
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Primary60,
                        unfocusedBorderColor = BorderMedium,
                        focusedTextColor = Neutral100,
                        unfocusedTextColor = Neutral100
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Numeric Keypad
                NumericKeypad(
                    onNumberClick = { number ->
                        amount = handleNumberInput(amount, number)
                    },
                    onBackspaceClick = {
                        amount = handleBackspace(amount)
                    }
                )
            }
        }
    }
}

@Composable
private fun NumericKeypad(
    onNumberClick: (String) -> Unit,
    onBackspaceClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xCCCCED3).copy(alpha = 0.76f),
                RoundedCornerShape(8.dp)
            )
            .padding(6.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        // Row 1: 1, 2, 3
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            KeypadButton("1", "ABC", onNumberClick, Modifier.weight(1f))
            KeypadButton("2", "DEF", onNumberClick, Modifier.weight(1f))
            KeypadButton("3", "GHI", onNumberClick, Modifier.weight(1f))
        }

        // Row 2: 4, 5, 6
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            KeypadButton("4", "JKL", onNumberClick, Modifier.weight(1f))
            KeypadButton("5", "MNO", onNumberClick, Modifier.weight(1f))
            KeypadButton("6", "PQRS", onNumberClick, Modifier.weight(1f))
        }

        // Row 3: 7, 8, 9
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            KeypadButton("7", "TUV", onNumberClick, Modifier.weight(1f))
            KeypadButton("8", "WXYZ", onNumberClick, Modifier.weight(1f))
            KeypadButton("9", "", onNumberClick, Modifier.weight(1f))
        }

        // Row 4: 0, backspace
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // 0 button
            KeypadButton("0", "", onNumberClick, Modifier.weight(1f))
            
            // Backspace button
            BackspaceButton(onBackspaceClick, Modifier.weight(1f))
        }
        
        // Spacer below the keypad
        Spacer(modifier = Modifier.height(46.dp))
    }
}

@Composable
private fun KeypadButton(
    number: String,
    letters: String,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(46.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(Neutral10)
            .clickable { onClick(number) },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.headlineSmall,
                color = Neutral100,
                fontWeight = FontWeight.Normal
            )
            if (letters.isNotEmpty()) {
                Text(
                    text = letters,
                    style = MaterialTheme.typography.labelSmall,
                    color = Neutral100,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun BackspaceButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(46.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(Neutral10)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "⌫",
            style = MaterialTheme.typography.headlineSmall,
            color = Neutral100,
            fontWeight = FontWeight.Normal
        )
    }
}

// Helper functions for amount input handling
private fun formatAmount(amount: String): String {
    return try {
        val cleanAmount = amount.replace("$", "").replace(",", "")
        val value = cleanAmount.toDoubleOrNull() ?: 0.0
        String.format("%.2f", value)
    } catch (e: Exception) {
        "0.00"
    }
}

private fun handleNumberInput(currentAmount: String, number: String): String {
    // Remove any existing formatting and get clean amount
    val cleanAmount = currentAmount.replace("$", "").replace(",", "")
    
    // If current amount is 0.00, start fresh with the new number
    if (cleanAmount == "0.00") {
        return String.format("%.2f", number.toDouble())
    }
    
    // Get the integer part (before decimal)
    val integerPart = cleanAmount.split(".")[0]
    
    // Don't allow more than 8 digits
    if (integerPart.length >= 8) {
        return currentAmount
    }
    
    // Add the new digit to the integer part and format
    val newIntegerPart = integerPart + number
    return String.format("%.2f", newIntegerPart.toDouble())
}

private fun handleBackspace(currentAmount: String): String {
    val cleanAmount = currentAmount.replace("$", "").replace(",", "")
    
    // If current amount is 0.00, return 0.00 (nothing happens)
    if (cleanAmount == "0.00") {
        return "0.00"
    }
    
    // Get the integer part (before decimal)
    val integerPart = cleanAmount.split(".")[0]
    
    // If only one digit, return 0.00
    if (integerPart.length <= 1) {
        return "0.00"
    }
    
    // Remove last digit from integer part and format
    val newIntegerPart = integerPart.dropLast(1)
    return String.format("%.2f", newIntegerPart.toDouble())
}
