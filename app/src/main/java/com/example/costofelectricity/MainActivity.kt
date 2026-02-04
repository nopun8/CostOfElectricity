package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CostOfElectricityApp()
        }
    }
}

@Composable
fun CostOfElectricityApp() {

    // State variables
    var consumption by remember { mutableStateOf("") }
    var price by remember { mutableStateOf(20f) }
    var lowVat by remember { mutableStateOf(false) }

    // Calculations
    val consumptionValue = consumption.toFloatOrNull() ?: 0f
    val roundedPrice = price.roundToInt() / 100f
    val baseCost = consumptionValue * roundedPrice
    val vatPercent = if (lowVat) 10 else 24
    val vatAmount = baseCost * vatPercent / 100
    val totalPayment = baseCost + vatAmount

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Cost of Electricity",
                style = MaterialTheme.typography.headlineMedium
            )

            OutlinedTextField(
                value = consumption,
                onValueChange = { consumption = it },
                label = { Text("Consumption (kWh)") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Text(text = "Price: €${"%.2f".format(roundedPrice)} / kWh")

            Slider(
                value = price,
                onValueChange = { price = it },
                valueRange = 5f..50f
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = lowVat,
                    onCheckedChange = { lowVat = it }
                )
                Text(text = "Use reduced VAT (10%)")
            }

            Surface(
                tonalElevation = 4.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(text = "Base cost: €${"%.2f".format(baseCost)}")
                    Text(text = "VAT ($vatPercent%): €${"%.2f".format(vatAmount)}")
                    Text(
                        text = "Total payment: €${"%.2f".format(totalPayment)}",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
