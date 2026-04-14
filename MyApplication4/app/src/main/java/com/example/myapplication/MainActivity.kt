package com.example.myapplication

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import java.util.Locale
import kotlin.math.pow

// ─────────────────────────────────────────────
// ViewModel — survives orientation changes
// ─────────────────────────────────────────────
class CarLoanViewModel : ViewModel() {
    var purchasePrice      by mutableStateOf(””)
    var downPayment        by mutableStateOf(””)
    var annualInterestRate by mutableFloatStateOf(5.0f)
    var selectedLoanYears  by mutableIntStateOf(3)
    var monthlyPayment     by mutableStateOf(””)

    ```
    val loanYearOptions = listOf(2, 3, 4, 5, 6, 7)

    fun calculate() {
        monthlyPayment = ""
        val price = purchasePrice.toDoubleOrNull()
        val down  = downPayment.toDoubleOrNull()
        if (price != null && down != null && price > 0 && down < price) {
            val mr = annualInterestRate / 100.0 / 12.0
            val L  = price - down
            val n  = selectedLoanYears * 12
            val P  = (mr * L) / (1 - (1 + mr).pow(-n.toDouble()))
            monthlyPayment = "%.2f".format(P)
        }
    }
    ```

}

// ─────────────────────────────────────────────
// Activity
// ─────────────────────────────────────────────
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CarLoanScreen()
                }
            }
        }
    }
}

// ─────────────────────────────────────────────
// Root — picks layout by orientation
// ─────────────────────────────────────────────
@Composable
fun CarLoanScreen(vm: CarLoanViewModel = viewModel()) {
    val configuration = LocalConfiguration.current
    if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        CarLoanLandscape(vm)
    } else {
        CarLoanPortrait(vm)
    }
}

// ─────────────────────────────────────────────
// Portrait layout
// ─────────────────────────────────────────────
@Composable
fun CarLoanPortrait(vm: CarLoanViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
// Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Black)
                .padding(vertical = 40.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = “🏎️”, fontSize = 90.sp)
                Spacer(Modifier.height(8.dp))
                Text(
                    “Loan Calculator”,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
                )
            }
        }

        ```
        // Inputs
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            PriceInputs(vm)
            Spacer(Modifier.height(16.dp))
            InterestSlider(vm)
            Spacer(Modifier.height(16.dp))
            LoanYearRadios(vm)
            Spacer(Modifier.height(32.dp))
            CalculateButton(vm)
            ResultSection(vm)
            Spacer(Modifier.height(40.dp))
        }
    }
    ```

}

// ─────────────────────────────────────────────
// Landscape layout
// ─────────────────────────────────────────────
@Composable
fun CarLoanLandscape(vm: CarLoanViewModel) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
// Left — header + inputs
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black, RoundedCornerShape(8.dp))
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(“🚗”, fontSize = 40.sp)
                    Text(
                        “Loan Calculator”,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            PriceInputs(vm)
            Spacer(Modifier.height(12.dp))
            InterestSlider(vm)
        }

        ```
        // Right — radio buttons + button + result
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(8.dp))
            LoanYearRadios(vm)
            Spacer(Modifier.height(16.dp))
            CalculateButton(vm)
            ResultSection(vm)
        }
    }
    ```

}

// ─────────────────────────────────────────────
// Shared composables
// ─────────────────────────────────────────────

@Composable
fun PriceInputs(vm: CarLoanViewModel) {
    Text(“Purchase Price ($)”, fontSize = 20.sp, color = Color.Gray)
    Spacer(Modifier.height(4.dp))
    OutlinedTextField(
        value = vm.purchasePrice,
        onValueChange = { vm.purchasePrice = it },
        placeholder = { Text(“e.g. 36589”) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(12.dp))
    Text(“Down Payment ($)”, fontSize = 20.sp, color = Color.Gray)
    Spacer(Modifier.height(4.dp))
    OutlinedTextField(
        value = vm.downPayment,
        onValueChange = { vm.downPayment = it },
        placeholder = { Text(“e.g. 4000”) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun InterestSlider(vm: CarLoanViewModel) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(“Annual Interest Rate”, fontSize = 14.sp, color = Color.Gray)
        Text(
            “${”%.2f”.format(vm.annualInterestRate)}%”,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Black
        )
    }
    Slider(
        value = vm.annualInterestRate,
        onValueChange = { vm.annualInterestRate = it },
        valueRange = 0.5f..20.0f,
        colors = SliderDefaults.colors(
            thumbColor = Color.Black,
            activeTrackColor = Color.Black
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun LoanYearRadios(vm: CarLoanViewModel) {
    Text(“Loan Length”, fontSize = 14.sp, color = Color.Gray)
    Spacer(Modifier.height(4.dp))
    Row(modifier = Modifier.fillMaxWidth()) {
        vm.loanYearOptions.take(3).forEach { year ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                RadioButton(
                    selected = vm.selectedLoanYears == year,
                    onClick = { vm.selectedLoanYears = year },
                    colors = RadioButtonDefaults.colors(selectedColor = Color.Black)
                )
                Text(”${year}yr”, fontSize = 13.sp, color = Color.DarkGray)
            }
        }
    }
    Row(modifier = Modifier.fillMaxWidth()) {
        vm.loanYearOptions.drop(3).forEach { year ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                RadioButton(
                    selected = vm.selectedLoanYears == year,
                    onClick = { vm.selectedLoanYears = year },
                    colors = RadioButtonDefaults.colors(selectedColor = Color.Black)
                )
                Text(”${year}yr”, fontSize = 13.sp, color = Color.DarkGray)
            }
        }
    }
}

@Composable
fun CalculateButton(vm: CarLoanViewModel) {
    Button(
        onClick = { vm.calculate() },
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        Text(“Calculate”, fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ResultSection(vm: CarLoanViewModel) {
    if (vm.monthlyPayment.isNotEmpty()) {
        Spacer(Modifier.height(24.dp))
        Text(“Monthly Payment”, fontSize = 14.sp, color = Color.Gray)
        Spacer(Modifier.height(4.dp))
        Text(
            “$${vm.monthlyPayment}”,
        fontSize = 48.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Black
        )
        Spacer(Modifier.height(6.dp))
        Text(
            “${vm.selectedLoanYears} years  •  ${”%.2f”.format(vm.annualInterestRate)}% APR”,
        fontSize = 13.sp,
        color = Color.Gray
        )
        Text(
            “Loan: $${”%.2f”.format(
            (vm.purchasePrice.toDoubleOrNull() ?: 0.0) - (vm.downPayment.toDoubleOrNull() ?: 0.0)
            )}  •  ${vm.selectedLoanYears * 12} payments”,
        fontSize = 13.sp,
        color = Color.Gray
        )
    }
}