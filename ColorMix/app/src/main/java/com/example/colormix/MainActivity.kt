package com.example.colormix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.colormix.ui.theme.ColorMixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ColorMixTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ColorMixScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ColorMixScreen(modifier: Modifier = Modifier) {
    var redValue by remember { mutableFloatStateOf(255.0f) }
    var greenValue by remember { mutableFloatStateOf(255.0f) }
    var blueValue by remember { mutableFloatStateOf(105.0f) }
    var showHex by remember { mutableStateOf(true) }

    val hexColor = String.format("#%02X%02X%02X", redValue.toInt(), greenValue.toInt(), blueValue.toInt())

    Column(
        verticalArrangement = Arrangement.Bottom,
        modifier = modifier
            .fillMaxSize()
            .background(Color(redValue.toInt(), greenValue.toInt(), blueValue.toInt(), 255))
    ) {
        if (showHex) {
            Text(
                text = hexColor,
                fontSize = 36.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
            )
        }

        Switch(
            checked = showHex,
            onCheckedChange = { showHex = it },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        

