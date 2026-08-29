package com.dogdogor.app.ui.pedidos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Producto(
    val nombre: String,
    val descripcion: String,
    val precio: String
)

private val productos = listOf(
    Producto(
        nombre = "🐶 Concentrado Premium",
        descripcion = "Alimento balanceado para perros adultos.",
        precio = "$85.000"
    ),
    Producto(
        nombre = "🦴 Hueso Mordedor",
        descripcion = "Juguete resistente para fortalecer la mordida.",
        precio = "$25.000"
    ),
    Producto(
        nombre = "🎾 Pelota Interactiva",
        descripcion = "Ideal para jugar y estimular la actividad física.",
        precio = "$18.000"
    )
)

@Composable
fun CatalogoScreen(
    onRegistrarPedido: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Nuestros Productos",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Descubre alimentos, juguetes y accesorios para el bienestar de tu mascota.",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(productos) { producto ->

                ProductoCard(producto = producto)
            }
        }

        Button(
            onClick = onRegistrarPedido,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar Pedido")
        }
    }
}

@Composable
fun ProductoCard(producto: Producto) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Text(
                text = producto.nombre,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = producto.descripcion,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = producto.precio,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}