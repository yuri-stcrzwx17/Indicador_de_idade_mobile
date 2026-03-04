package com.aulasandroid.gerenciadordeidades

import android.R.attr.text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import java.lang.reflect.Modifier

@Composable
fun gerenciadorDeIdades(modifier: Modifier = Modifier) {

    var idade by remember { mutableStateOf(0) }
    var resultado by remember { mutableStateOf("") }

    Column(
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

        Button (
            onClick = {
                if (idade < 180) {
                    idade++
                }
            },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Aumentar")
        }

        Button(
            onClick = {
                if (idade > 0) {
                    idade--
                }
            },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Diminuir")
        }

        Button(
            onClick = {
                resultado = when {
                    idade < 0 -> "Idade inválida"
                    idade > 180 -> "Idade inválida"
                    idade < 18 -> "Você é menor de idade"
                    else -> "Você é maior de idade"
                }
            },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Verificar")
        }

        Text(
            text = resultado,
            fontSize = 20.sp,
            color = Color.Red,
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}