package com.dogdogor.app.repository

import com.dogdogor.app.model.Cliente

class ClienteRepository {

    private val clientes = mutableListOf(
        Cliente(
            id = 1,
            nombre = "Juan Pérez",
            correo = "juan@email.com",
            telefono = "3001234567",
            direccion = "No registrada"
        ),
        Cliente(
            id = 2,
            nombre = "María Gómez",
            correo = "maria@email.com",
            telefono = "3119876543",
            direccion = "No registrada"
        )
    )

    fun obtenerClientes(): List<Cliente> {
        return clientes.toList()
    }

    fun agregarCliente(cliente: Cliente) {
        clientes.add(cliente)
    }
}