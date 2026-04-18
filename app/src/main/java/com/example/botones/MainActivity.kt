package com.example.botones

// Importaciones necesarias para Android y Jetpack Compose
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

// Componentes de diseño
import androidx.compose.foundation.layout.*

// Componentes de Material Design
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
// Modificadores para diseño
import androidx.compose.ui.Modifier
// Para usar colores
import androidx.compose.ui.graphics.Color
// Para vista previa
import androidx.compose.ui.tooling.preview.Preview
// Unidad de medida (dp)
import androidx.compose.ui.unit.dp
// Tema del proyecto
import com.example.botones.ui.theme.BotonesTheme


// Clase principal de la aplicación
class MainActivity : ComponentActivity() {

    // Método que se ejecuta al iniciar la app
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Permite usar toda la pantalla
        enableEdgeToEdge()

        // Aquí se define la interfaz con Compose
        setContent {
            BotonesTheme {
                Miaplicacion()
            }
        }
    }
}


// Función composable (interfaz gráfica)
@Composable
fun Miaplicacion() {

    // Column organiza los elementos de forma vertical
    Column(
        modifier = Modifier
            .fillMaxSize()      // Ocupa toda la pantalla
            .padding(16.dp)     // Espacio interno
    ) {

        // Row organiza elementos de forma horizontal
        Row(
            modifier = Modifier.fillMaxWidth(), // Ocupa todo el ancho
            horizontalArrangement = Arrangement.SpaceBetween // Separa elementos
        ) {

            // Texto principal (título)
            Text(
                text = "Curso de Android",
                style = MaterialTheme.typography.titleLarge
            )

            // Texto secundario con color
            Text(
                text = "ITMA II paps!",
                color = Color.Blue
            )
        }

        // Espacio entre elementos
        Spacer(modifier = Modifier.height(20.dp))

        // Texto descriptivo
        Text(
            text = "Esta es una descripción de lo que estamos aprendiendo hoy."
        )

        // Botón
        Button(
            onClick = {
                // Aquí va la lógica cuando se presiona el botón
            },
            modifier = Modifier.fillMaxWidth() // Ocupa todo el ancho
        ) {
            Text(text = "Empezar ahora")
        }
    }
}


// Vista previa en Android Studio
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPrevia() {
    BotonesTheme {
        Miaplicacion()
    }
}