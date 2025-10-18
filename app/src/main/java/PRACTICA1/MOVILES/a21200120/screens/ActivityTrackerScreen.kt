package PRACTICA1.MOVILES.a21200120.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityTrackerScreen(navController: NavController) {
    // --- Estados para guardar la entrada del usuario ---
    var activityType by remember { mutableStateOf("Correr") }
    var duration by remember { mutableStateOf("") }
    var intensity by remember { mutableStateOf("Media") }
    var resultMessage by remember { mutableStateOf("") }

    // --- Listas de opciones ---
    val activityOptions = listOf("Correr", "Caminar", "Nadar", "Ciclismo", "Yoga")
    val intensityOptions = listOf("Baja", "Media", "Alta")
    var expanded by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Registro de Actividad Física", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(24.dp))

        // --- Dropdown para Tipo de Actividad ---
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = activityType,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tipo de actividad") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                activityOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            activityType = option
                            expanded = false
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        // --- Campo de texto para Duración ---
        OutlinedTextField(
            value = duration,
            onValueChange = { duration = it },
            label = { Text("Duración (en minutos)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        // --- RadioButtons para Intensidad ---
        Text("Intensidad", style = MaterialTheme.typography.bodyLarge)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            intensityOptions.forEach { option ->
                Row(
                    Modifier.selectable(
                        selected = (option == intensity),
                        onClick = { intensity = option }
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = (option == intensity),
                        onClick = { intensity = option }
                    )
                    Text(text = option)
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        // --- Botón de Cálculo ---
        Button(
            onClick = {
                val durationValue = duration.toIntOrNull()

                // Validaciones
                if (duration.isBlank()) {
                    Toast.makeText(context, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                } else if (durationValue == null || durationValue <= 0) {
                    Toast.makeText(context, "La duración debe ser un número entero positivo", Toast.LENGTH_SHORT).show()
                } else {
                    // Cálculo de calorías
                    val caloriesPerMinute = when (activityType) {
                        "Correr" -> 10
                        "Caminar" -> 5
                        "Nadar" -> 8
                        "Ciclismo" -> 7
                        "Yoga" -> 4
                        else -> 0
                    }
                    val intensityFactor = when (intensity) {
                        "Baja" -> 0.8
                        "Media" -> 1.0
                        "Alta" -> 1.2
                        else -> 1.0
                    }
                    val totalCalories = caloriesPerMinute * durationValue * intensityFactor
                    resultMessage = "Calorías quemadas: %.2f".format(totalCalories)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular Calorías")
        }

        // --- Mensaje con el resultado ---
        if (resultMessage.isNotEmpty()) {
            Text(resultMessage, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 16.dp))
        }

        Spacer(modifier = Modifier.weight(1f))

        // --- Botón para volver al menú ---
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Regresar al Menú Principal")
        }
    }
}


