/**
 * ==========================================================
 * Componente: CardProducto
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente representa una tarjeta de producto.
 * Muestra la información de un producto y permite
 * agregarlo al carrito mediante un mensaje de confirmación.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/CardProducto.css';

/* ==========================================================
   IMPORTACIÓN DE HOOKS
========================================================== */

import { useState } from 'react';

/* ==========================================================
   COMPONENTE CARDPRODUCTO
========================================================== */

/**
 * Muestra la información de un producto.
 */
function CardProducto({ emoji, nombre, descripcion, precio }) {

    /* Estado para mostrar el mensaje */
    const [mensaje, setMensaje] = useState("");

    /* Función del botón */
    function agregarCarrito(){

        setMensaje("✅ Producto agregado al carrito.");

    }

    return(

        <section className="card-producto">

            {/* Icono */}
            <div className="icono-producto">

                {emoji}

            </div>

            {/* Nombre */}
            <h2>{nombre}</h2>

            {/* Descripción */}
            <p>{descripcion}</p>

            {/* Precio */}
            <h3>{precio}</h3>

            {/* Botón */}
            <button onClick={agregarCarrito}>

                Agregar al carrito

            </button>

            {/* Mensaje */}
            <p className="mensaje">

                {mensaje}

            </p>

        </section>

    );

}

export default CardProducto;