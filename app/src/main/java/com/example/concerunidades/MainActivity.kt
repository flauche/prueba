package com.example.concerunidades

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.concerunidades.ui.theme.ConcerUnidadesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConcerUnidadesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ConvertirUnidades(Modifier.padding(innerPadding), "CentrimetrosToPulgadas", 3.0)

                    /*Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )*/
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun ConvertirUnidades(modifier: Modifier = Modifier, operacion: String, entrada:Double): Double {
    var salida = 0.0
    Text(
        text = "Operaciones disponibles: \nMillasToKm \nKmToMillas \nCentrimetrosToPulgadas \nPulgadasToCm \nGalonToLitro \nLitroToGalon \nLibraToKg \nKgToLibra \n" ,
    )
    when(operacion){
        "MillasToKm" -> {salida= entrada/0.621371}
        "KmToMillas" -> {salida= entrada*0.621371}
        "CentrimetrosToPulgadas" -> {salida= entrada/2.54}
        "PulgadasToCm" -> {salida= entrada*2.54}
        "GalonToLitro" ->{salida= entrada*3.78541}
        "LitroToGalon" ->{salida= entrada/3.78541}
        "LibraToKg" ->{salida= entrada/2.20462}
        "KgToLibra" ->{salida= entrada*2.20462}
    }
    Text(
        text = "\n\n\n\n\n\n\n\n\n\nConversor: $operacion \n Entrada: $entrada \nSalida: $salida" ,
    )
    return (salida)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ConcerUnidadesTheme {
        Greeting("Android")
    }
}