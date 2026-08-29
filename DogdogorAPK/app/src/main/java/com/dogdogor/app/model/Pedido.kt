package com.dogdogor.app.model

data class Pedido(
    val id: Int = 0,
    val cliente: String,
    val producto: String,
    val cantidad: Int,
    val metodoPago: String,
    val direccionEntrega: String
)