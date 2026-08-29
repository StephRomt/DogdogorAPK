package com.dogdogor.app.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.dogdogor.app.model.Pedido
import com.dogdogor.app.repository.PedidoRepository

class PedidoViewModel : ViewModel() {

    private val repository = PedidoRepository()

    private val _pedidos = mutableStateListOf<Pedido>()

    val pedidos: List<Pedido>
        get() = _pedidos

    init {
        cargarPedidos()
    }

    private fun cargarPedidos() {
        _pedidos.clear()
        _pedidos.addAll(repository.obtenerPedidos())
    }

    fun agregarPedido(
        cliente: String,
        producto: String,
        cantidad: Int,
        metodoPago: String,
        direccionEntrega: String
    ) {

        val nuevoId = (_pedidos.maxOfOrNull { it.id } ?: 0) + 1

        val nuevoPedido = Pedido(
            id = nuevoId,
            cliente = cliente,
            producto = producto,
            cantidad = cantidad,
            metodoPago = metodoPago,
            direccionEntrega = direccionEntrega
        )

        repository.agregarPedido(nuevoPedido)
        _pedidos.add(nuevoPedido)
    }
}