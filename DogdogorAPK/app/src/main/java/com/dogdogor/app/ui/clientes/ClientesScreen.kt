package com.dogdogor.app.ui.clientes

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dogdogor.app.model.Cliente
import com.dogdogor.app.viewmodel.ClienteViewModel

@Composable
fun ClientesScreen(
    viewModel: ClienteViewModel,
    onIrAPedidos: () -> Unit = {}
) {

    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        item {

            Text(
                text = "Gestión de Clientes",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Registrar nuevo cliente",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(
                    top = 8.dp,
                    bottom = 12.dp
                )
            )

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = {
                    Text("Nombre completo")
                },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                label = {
                    Text("Correo electrónico")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = {
                    Text("Teléfono")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = {
                    Text("Dirección")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Button(
                onClick = {

                    if (
                        nombre.isNotBlank() &&
                        correo.isNotBlank() &&
                        telefono.isNotBlank()
                    ) {

                        viewModel.agregarCliente(
                            nombre = nombre,
                            correo = correo,
                            telefono = telefono,
                            direccion = direccion
                        )

                        nombre = ""
                        correo = ""
                        telefono = ""
                        direccion = ""
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            ) {
                Text("Registrar cliente")
            }

            Button(
                onClick = onIrAPedidos,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text("Continuar a Pedidos")
            }

            Text(
                text = "Clientes registrados",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(
                    top = 16.dp,
                    bottom = 8.dp
                )
            )
        }

        items(viewModel.clientes) { cliente ->
            ClienteCard(cliente)
        }
    }
}

@Composable
fun ClienteCard(cliente: Cliente) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Text(
                text = cliente.nombre,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Correo: ${cliente.correo}"
            )

            Text(
                text = "Teléfono: ${cliente.telefono}"
            )

            Text(
                text = "Dirección: ${cliente.direccion}"
            )
        }
    }
}