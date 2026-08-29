package com.dogdogor.app.repository

import com.dogdogor.app.model.Pedido

class PedidoRepository {

    private val pedidos = mutableListOf<Pedido>()

    fun obtenerPedidos(): List<Pedido> {
        return pedidos.toList()
    }

    fun agregarPedido(pedido: Pedido) {
        pedidos.add(pedido)
    }
}