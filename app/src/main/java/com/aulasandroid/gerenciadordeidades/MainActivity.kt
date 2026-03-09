package com.aulasandroid.gerenciadordeidades

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.gerenciadordeidades.ui.theme.GerenciadorDeIdadesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GerenciadorDeIdadesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GerenciadorDeIdades(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun GerenciadorDeIdades(modifier: Modifier = Modifier) {
    var idade by remember { mutableStateOf(0) }
    var resultado by remember { mutableStateOf(calcularResultado(idade)) }

    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Diga qual a sua idade",
            color = Color.Blue,
            fontSize = 28.sp,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Use os botões para informar sua idade",
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Text(
            text = "$idade",
            fontSize = 32.sp,
            modifier = Modifier.padding(16.dp)
        )

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Button(
                onClick = {
                    if (idade <= 180) {
                        idade++
                        resultado = calcularResultado(idade)
                    }
                },
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text("+")
            }

            Button(
                onClick = {
                    if (idade >= 0) {
                        idade--
                        resultado = calcularResultado(idade)
                    }
                },
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text("-")
            }
        }

        Text(
            text = resultado,
            fontSize = 20.sp,
            color = when {
                resultado.contains("inválida") -> Color.Red
                resultado == "Maior de idade" -> Color.Green
                else -> Color.Blue
            },
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

fun calcularResultado(idade: Int): String {
    return when {
        idade <= 0 || idade >= 180 -> "Idade inválida"
        idade < 18 -> "Menor de idade"
        else -> "Maior de idade"
    }
}