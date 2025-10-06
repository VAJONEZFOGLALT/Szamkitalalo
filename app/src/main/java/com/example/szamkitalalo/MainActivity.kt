package com.example.szamkitalalo

import android.os.Bundle
import android.widget.EditText
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.szamkitalalo.ui.theme.SzamkitalaloTheme
import java.lang.System.console
import kotlin.collections.minusAssign
import kotlin.compareTo
import kotlin.random.Random
import kotlin.text.compareTo

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SzamkitalaloTheme {
                SzamkitalaloTheme {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        Szamkitalalo(
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }

    @Composable
    fun Szamkitalalo(modifier: Modifier = Modifier) {
        var tipp by remember { mutableStateOf("") }
        var random by remember { mutableStateOf(Random.nextInt(1, 101)) }
        var guess by remember { mutableStateOf(0) }
        var elet by remember { mutableStateOf(5) }
        var message by remember { mutableStateOf("") }
        Column(
            modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Számkitaláló játék"
            )
            Spacer(modifier = Modifier.padding(5.dp))
            Text(
                when (elet) {
                    5 -> "${elet}❤❤❤❤❤"
                    4 -> "${elet}❤❤❤❤"
                    3 -> "${elet}❤❤❤"
                    2 -> "${elet}❤❤"
                    1 -> "${elet}❤"
                    else -> "${elet}\uD83D\uDC94"
                }
            )
            Spacer(modifier = Modifier.padding(10.dp))
            TextField(
                value = tipp,
                onValueChange = { tipp = it },
                label = { Text("1 és 100 közötti szám") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

            )
            Spacer(modifier = Modifier.padding(5.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(25.dp)
            ){
                Button(
                    onClick = {
                        val value = tipp.toInt()
                        if (elet > 0) {
                            guess = value
                            if (guess > random) {
                                message = "Kisebb számra gondoltam!"
                                elet -= 1
                            } else if (guess < random) {
                                message = "Nagyobb számra gondoltam!"
                                elet -= 1
                            } else {
                                message = "Eltaláltad, nyertél!"
                            }
                        }
                    },
                    enabled = elet > 0
                ) {
                    Text(text = "Tipp")
                }
                Button(
                    onClick = {
                        tipp = ""
                        guess = 0
                        elet = 5
                        message = ""
                        random = Random.nextInt(1, 101)
                    }
                ) {
                    Text(text = "Újrakezdés")
                }
            }
            Spacer(modifier = Modifier.padding(10.dp))
            if (elet <= 0) {
                Text(text = "Vesztettél!")
            } else {
                Text(text = message)
            }
        }
    }
}
