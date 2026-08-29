package com.dogdogor.app.model

data class Cliente(
    val id: Int = 0,
    val nombre: String,
    val correo: String,
    val telefono: String,
    val direccion: String
)