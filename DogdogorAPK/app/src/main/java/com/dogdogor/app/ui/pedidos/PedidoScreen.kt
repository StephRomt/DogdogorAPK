package com.dogdogor.app.ui.pedidos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dogdogor.app.viewmodel.PedidoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidoScreen(
    viewModel: PedidoViewModel,
    onPedidoRegistrado: () -> Unit
) {

    var cliente by remember { mutableStateOf("") }
    var producto by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("1") }
    var metodoPago by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }

    val productos = listOf(
        "🐶 Concentrado Premium",
        "🦴 Hueso Mordedor",
        "🎾 Pelota Interactiva"
    )

    val metodosPago = listOf(
        "Efectivo",
        "Tarjeta Débito",
        "Tarjeta Crédito",
        "Transferencia"
    )

    var productoExpandido by remember { mutableStateOf(false) }
    var pagoExpandido by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Registro de Pedidos",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Ingrese la información del pedido",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = cliente,
            onValueChange = { cliente = it },
            label = { Text("Nombre del Cliente") },
            modifier = Modifier.fillMaxWidth()
        )

        ExposedDropdownMenuBox(
            expanded = productoExpandido,
            onExpandedChange = {
                productoExpandido = !productoExpandido
            }
        ) {

            TextField(
                value = producto,
                onValueChange = {},
                readOnly = true,
                label = { Text("Producto") },
                placeholder = { Text("Seleccione un producto") },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            DropdownMenu(
                expanded = productoExpandido,
                onDismissRequest = {
                    productoExpandido = false
                }
            ) {

                productos.forEach { item ->

                    DropdownMenuItem(
                        text = {
                            Text(item)
                        },
                        onClick = {
                            producto = item
                            productoExpandido = false
                        }
                    )
                }
            }
        }

        OutlinedTextField(
            value = cantidad,
            onValueChange = { cantidad = it },
            label = { Text("Cantidad") },
            modifier = Modifier.fillMaxWidth()
        )

        ExposedDropdownMenuBox(
            expanded = pagoExpandido,
            onExpandedChange = {
                pagoExpandido = !pagoExpandido
            }
        ) {

            TextField(
                value = metodoPago,
                onValueChange = {},
                readOnly = true,
                label = { Text("Método de Pago") },
                placeholder = { Text("Seleccione un método") },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            DropdownMenu(
                expanded = pagoExpandido,
                onDismissRequest = {
                    pagoExpandido = false
                }
            ) {

                metodosPago.forEach { metodo ->

                    DropdownMenuItem(
                        text = {
                            Text(metodo)
                        },
                        onClick = {
                            metodoPago = metodo
                            pagoExpandido = false
                        }
                    )
                }
            }
        }

        OutlinedTextField(
            value = direccion,
            onValueChange = { direccion = it },
            label = { Text("Dirección de entrega") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Button(
            onClick = {

                val cantidadNumerica = cantidad.toIntOrNull() ?: 0

                if (
                    cliente.isNotBlank() &&
                    producto.isNotBlank() &&
                    cantidadNumerica > 0 &&
                    metodoPago.isNotBlank() &&
                    direccion.isNotBlank()
                ) {

                    viewModel.agregarPedido(
                        cliente = cliente.trim(),
                        producto = producto,
                        cantidad = cantidadNumerica,
                        metodoPago = metodoPago,
                        direccionEntrega = direccion.trim()
                    )

                    cliente = ""
                    producto = ""
                    cantidad = "1"
                    metodoPago = ""
                    direccion = ""

                    onPedidoRegistrado()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Registrar Pedido")
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )
    }
}