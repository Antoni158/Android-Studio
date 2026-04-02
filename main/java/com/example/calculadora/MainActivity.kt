package com.example.calculadora


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalculadoraApp()
        }
    }
}

@Composable
fun CalculadoraApp() {

    var pantalla by remember { mutableStateOf("0") }
    var operacion by remember { mutableStateOf("") }
    var numero1 by remember { mutableDoubleStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {

        // Pantalla
        Text(
            text = pantalla,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.fillMaxWidth(),
            textAlign = androidx.compose.ui.text.style.TextAlign.End
        )

        Spacer(modifier = Modifier.height(20.dp))

        @Composable
        fun boton(texto: String, onClick: () -> Unit) {
            Button(
                onClick = onClick,
                modifier = Modifier
                    .padding(4.dp)
                    .weight(1f)
            ) {
                Text(texto, style = MaterialTheme.typography.titleLarge)
            }
        }

        // FILAS DE BOTONES
        val filas = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("0", "C", "=", "+")
        )

        filas.forEach { fila ->
            Row(modifier = Modifier.fillMaxWidth()) {
                fila.forEach { texto ->
                    boton(texto) {

                        when (texto) {

                            "C" -> {
                                pantalla = "0"
                                operacion = ""
                                numero1 = 0.0
                            }

                            "+", "-", "*", "/" -> {
                                numero1 = pantalla.toDouble()
                                operacion = texto
                                pantalla = "0"
                            }

                            "=" -> {
                                val numero2 = pantalla.toDouble()

                                val resultado = when (operacion) {
                                    "+" -> numero1 + numero2
                                    "-" -> numero1 - numero2
                                    "*" -> numero1 * numero2
                                    "/" -> if (numero2 == 0.0) 0.0 else numero1 / numero2
                                    else -> 0.0
                                }

                                pantalla = resultado.toString()
                            }

                            else -> {
                                pantalla = if (pantalla == "0") texto else pantalla + texto
                            }
                        }
                    }
                }
            }
        }
    }
}

