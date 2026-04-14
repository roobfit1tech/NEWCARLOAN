package com.example.myapplication

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import java.util.Locale
import kotlin.math.pow




class CarLoanViewModel : ViewModel() {
    var purchasePrice  by mutableStateOf("")
    var downPayment    by mutableStateOf("")
    var selectedRate   by mutableStateOf("3%")
    var selectedYears  by mutableStateOf("5 years")
    var monthlyPayment by mutableStateOf("0.00")

    val rateOptions = listOf("3%", "5%", "7%", "10%")
    val yearOptions = listOf("2 years", "3 years", "5 years", "6 years")

    fun calculate() {
        val price = purchasePrice.toDoubleOrNull() ?: 0.0
        val down  = downPayment.toDoubleOrNull()   ?: 0.0
        val loan  = price - down
        val rate  = selectedRate.replace("%", "").toDoubleOrNull() ?: 0.0
        val years = selectedYears.split(" ")[0].toIntOrNull() ?: 5

        if (loan > 0) {
            val mr = (rate / 100) / 12
            val n  = years * 12
            val p  = if (mr > 0) {
                (mr * loan) / (1 - (1 + mr).pow(-n.toDouble()))
            } else {
                loan / n
            }
            monthlyPayment = String.format(Locale.US, "%.2f", p)
        } else {
            monthlyPayment = "0.00"
        }
    }
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CarLoanApp()
                }
            }
        }
    }
}


@Composable
fun CarLoanApp(vm: CarLoanViewModel = viewModel()) {
    val configuration = LocalConfiguration.current
    if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        CarLoanLandscape(vm)
    } else {
        CarLoanPortrait(vm)
    }
}

@Composable
fun CarLoanPortrait(vm: CarLoanViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Car Loan Calculator", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = vm.purchasePrice,
            onValueChange = { vm.purchasePrice = it },
            label = { Text("Purchase price?") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = vm.downPayment,
            onValueChange = { vm.downPayment = it },
            label = { Text("Down payment?") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Text("Interest rate?", fontWeight = FontWeight.Medium)
        vm.rateOptions.forEach { option ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = (option == vm.selectedRate),
                    onClick = { vm.selectedRate = option }
                )
                Text(option)
            }
        }

        Spacer(Modifier.height(12.dp))

        Text("Loan duration?", fontWeight = FontWeight.Medium)
        vm.yearOptions.forEach { option ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = (option == vm.selectedYears),
                    onClick = { vm.selectedYears = option }
                )
                Text(option)
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(
            "Monthly payment: \$${vm.monthlyPayment}",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { vm.calculate() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate")
        }
    }
}


@Composable
fun CarLoanLandscape(vm: CarLoanViewModel) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Left column — text inputs
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Car Loan Calculator", fontSize = 22.sp, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = vm.purchasePrice,
                onValueChange = { vm.purchasePrice = it },
                label = { Text("Purchase price?") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = vm.downPayment,
                onValueChange = { vm.downPayment = it },
                label = { Text("Down payment?") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Text(
                "Monthly payment: \$${vm.monthlyPayment}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = { vm.calculate() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate")
            }
        }

        // Right column — radio button groups
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Interest rate?", fontWeight = FontWeight.Medium)
            vm.rateOptions.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = (option == vm.selectedRate),
                        onClick = { vm.selectedRate = option }
                    )
                    Text(option)
                }
            }

            Spacer(Modifier.height(12.dp))

            Text("Loan duration?", fontWeight = FontWeight.Medium)
            vm.yearOptions.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = (option == vm.selectedYears),
                        onClick = { vm.selectedYears = option }
                    )
                    Text(option)
                }
            }
        }
    }
}