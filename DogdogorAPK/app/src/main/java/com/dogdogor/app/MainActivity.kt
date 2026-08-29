package com.dogdogor.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.dogdogor.app.ui.clientes.ClientesScreen
import com.dogdogor.app.ui.pedidos.CatalogoScreen
import com.dogdogor.app.ui.pedidos.ConfirmacionPedidoScreen
import com.dogdogor.app.ui.pedidos.PedidoScreen
import com.dogdogor.app.ui.theme.DogdogorTheme
import com.dogdogor.app.viewmodel.ClienteViewModel
import com.dogdogor.app.viewmodel.PedidoViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val clienteViewModel = ClienteViewModel()
        val pedidoViewModel = PedidoViewModel()

        setContent {

            DogdogorTheme {

                var pantalla by remember {
                    mutableStateOf("clientes")
                }

                androidx.compose.foundation.layout.Box(
                    modifier = Modifier.fillMaxSize()
                ) {

                    when (pantalla) {

                        // =================================================
                        // MÓDULO 1 - GESTIÓN DE CLIENTES
                        // =================================================
                        "clientes" -> {

                            ClientesScreen(
                                viewModel = clienteViewModel,
                                onIrAPedidos = {
                                    pantalla = "catalogo"
                                }
                            )
                        }

                        // =================================================
                        // MÓDULO 2 - CATÁLOGO DE PRODUCTOS
                        // =================================================
                        "catalogo" -> {

                            CatalogoScreen(
                                onRegistrarPedido = {
                                    pantalla = "pedido"
                                }
                            )
                        }

                        // =================================================
                        // MÓDULO 2 - REGISTRO DE PEDIDOS
                        // =================================================
                        "pedido" -> {

                            PedidoScreen(
                                viewModel = pedidoViewModel,
                                onPedidoRegistrado = {
                                    pantalla = "confirmacion"
                                }
                            )
                        }

                        // =================================================
                        // CONFIRMACIÓN DEL PEDIDO
                        // =================================================
                        "confirmacion" -> {

                            ConfirmacionPedidoScreen(
                                onNuevoPedido = {
                                    pantalla = "pedido"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}