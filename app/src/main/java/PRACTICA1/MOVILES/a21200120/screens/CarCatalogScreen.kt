package PRACTICA1.MOVILES.a21200120.screens // FIX: Removed "import" from the package name

import PRACTICA1.MOVILES.a21200120.data.Car
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import PRACTICA1.MOVILES.a21200120.data.getMockCars // Importa la lista de autos
import java.text.NumberFormat
import java.util.Locale

@Composable
fun CarCatalogScreen(navController: NavController) {
    // Obtenemos la lista de autos y calculamos el costo total
    val cars = getMockCars()
    val totalCost = cars.sumOf { it.price }
    // Formato para mostrar el precio como moneda
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            "Catálogo de Autos Deportivos",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )

        // --- Lista de autos con LazyColumn ---
        LazyColumn(
            modifier = Modifier.weight(1f), // Para que ocupe el espacio disponible
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(cars) { car ->
                CarCard(car = car, currencyFormat = currencyFormat)
            }
        }

        Divider(modifier = Modifier.padding(horizontal = 16.dp))

        // --- Muestra del costo total ---
        Text(
            "Costo Total: ${currencyFormat.format(totalCost)}",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.End)
                .padding(16.dp)
        )

        // --- Botón para volver al menú ---
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
        ) {
            Text("Regresar al Menú Principal")
        }
    }
}

@Composable
fun CarCard(car: Car, currencyFormat: NumberFormat) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column {
            // --- Imagen del auto ---
            Image(
                painter = rememberAsyncImagePainter(car.imageUrl),
                contentDescription = "Imagen de ${car.brand} ${car.model}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop // Asegura que la imagen cubra el espacio
            )

            // --- Información del auto ---
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "${car.brand} ${car.model}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Precio: ${currencyFormat.format(car.price)}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
