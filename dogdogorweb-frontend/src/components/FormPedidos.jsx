/**
 * ==========================================================
 * Componente: FormPedidos
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente permite registrar un nuevo pedido
 * realizado por un cliente. Incluye información del
 * cliente, producto, cantidad, método de pago y
 * dirección de entrega.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/FormPedidos.css';

/* ==========================================================
   COMPONENTE FORMPEDIDOS
========================================================== */

/**
 * Muestra el formulario para registrar pedidos.
 */
function FormPedidos() {

    return (

        <section className="formulario-pedido">

            {/* Título */}
            <h2>Registro de Pedidos</h2>

            <form>

                {/* Cliente */}
                <label>Nombre del Cliente</label>

                <input
                    type="text"
                    placeholder="Ingrese el nombre del cliente"
                />

                {/* Producto */}
                <label>Producto</label>

                <select>

                    <option>Seleccione un producto</option>

                    <option>🐶 Concentrado Premium</option>

                    <option>🦴 Hueso Mordedor</option>

                    <option>🎾 Pelota Interactiva</option>

                </select>

                {/* Cantidad */}
                <label>Cantidad</label>

                <input
                    type="number"
                    min="1"
                    placeholder="Cantidad"
                />

                {/* Método de pago */}
                <label>Método de Pago</label>

                <select>

                    <option>Efectivo</option>

                    <option>Tarjeta Débito</option>

                    <option>Tarjeta Crédito</option>

                    <option>Transferencia</option>

                </select>

                {/* Dirección */}
                <label>Dirección de entrega</label>

                <input
                    type="text"
                    placeholder="Ingrese la dirección"
                />

                {/* Botón */}
                <button>

                    Registrar Pedido

                </button>

            </form>

        </section>

    );

}

/* Exporta el componente */
export default FormPedidos;