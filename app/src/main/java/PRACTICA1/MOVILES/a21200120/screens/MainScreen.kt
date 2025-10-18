package PRACTICA1.MOVILES.a21200120.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun MainScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Menú Principal", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { navController.navigate("water_consumption_screen") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculadora de Consumo de Agua")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("activity_tracker_screen") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registro de Actividad Física")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("car_catalog_screen") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Catálogo de Autos Deportivos")
        }
    }
}
