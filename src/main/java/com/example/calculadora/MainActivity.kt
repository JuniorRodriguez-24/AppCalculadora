package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.util.Log
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Calculadora()
        }
    }
}

@Composable
fun Calculadora() {
    var result by remember { mutableStateOf("") }
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            Text(text = result, style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(20.dp))

            val buttons = listOf(
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "C", "0", "=", "+"
            )

            buttons.chunked(4).forEach { row ->
                Row {
                    row.forEach { button ->
                        Button(
                            onClick = { result = calculateResult(result, button) },
                            modifier = Modifier.weight(1f).padding(8.dp)
                        )
                        {

                            Text(button)
                        }
                    }
                }
            }
        } //Fin Column
    } // Fin Surface
} // Fin Calculadora
fun calculateResult(currentResult: String, input: String): String {
    return when (input) {
        "C" -> ""
        "=" -> {
            try {
                evaluarExpresion(currentResult)
            } catch (e: Exception) {
                Log.e("CalculadoraError", "Error al evaluar: ${e.message}", e)
                "Error"
            }
        }
        else -> currentResult + input
    }
}

fun evaluarExpresion(expresion: String): String {

    val operadores = charArrayOf('+', '-', '*', '/')
    val operadorPresente = expresion.find { it in operadores } ?: return expresion

    val partes = expresion.split(operadorPresente)
    if (partes.size < 2) return expresion

    val num1 = partes[0].toDoubleOrNull() ?: 0.0
    val num2 = partes[1].toDoubleOrNull() ?: 0.0

    val resultado = when (operadorPresente) {
        '+' -> num1 + num2
        '-' -> num1 - num2
        '*' -> num1 * num2
        '/' -> if (num2 != 0.0) num1 / num2 else "Error"
        else -> 0.0
    }

    return resultado.toString()
}