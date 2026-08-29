package com.dogdogor.app.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.dogdogor.app.model.Cliente
import com.dogdogor.app.repository.ClienteRepository

class ClienteViewModel : ViewModel() {

    private val repository = ClienteRepository()

    private val _clientes = mutableStateListOf<Cliente>()

    val clientes: List<Cliente>
        get() = _clientes

    init {
        cargarClientes()
    }

    private fun cargarClientes() {
        _clientes.clear()
        _clientes.addAll(repository.obtenerClientes())
    }

    fun agregarCliente(
        nombre: String,
        correo: String,
        telefono: String,
        direccion: String
    ) {
        val nuevoId = (_clientes.maxOfOrNull { it.id } ?: 0) + 1

        val nuevoCliente = Cliente(
            id = nuevoId,
            nombre = nombre,
            correo = correo,
            telefono = telefono,
            direccion = direccion
        )

        repository.agregarCliente(nuevoCliente)
        _clientes.add(nuevoCliente)
    }
}