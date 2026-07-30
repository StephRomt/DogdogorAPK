/**
 * ==========================================================
 * Componente: CatalogoProductos
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente muestra el catálogo principal de productos
 * de la tienda. Utiliza varias tarjetas reutilizables para
 * presentar diferentes productos para mascotas.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/CatalogoProductos.css';

/* ==========================================================
   IMPORTACIÓN DE COMPONENTES
========================================================== */

import CardProducto from './CardProducto';

/* ==========================================================
   COMPONENTE CATÁLOGO
========================================================== */

/**
 * Muestra el catálogo principal de productos.
 */
function CatalogoProductos() {

    return (

        <section className="catalogo">

            {/* Título */}
            <h2>Nuestros Productos</h2>

            {/* Descripción */}
            <p>

                Descubre alimentos, juguetes y accesorios para el bienestar de tu mascota.

            </p>

            {/* Tarjetas */}
            <div className="contenedor-productos">

                <CardProducto

                    emoji="🐶"

                    nombre="Concentrado Premium"

                    descripcion="Alimento balanceado para perros adultos."

                    precio="$85.000"

                />

                <CardProducto

                    emoji="🦴"

                    nombre="Hueso Mordedor"

                    descripcion="Juguete resistente para fortalecer la mordida."

                    precio="$25.000"

                />

                <CardProducto

                    emoji="🎾"

                    nombre="Pelota Interactiva"

                    descripcion="Ideal para jugar y estimular la actividad física."

                    precio="$18.000"

                />

            </div>

        </section>

    );

}

export default CatalogoProductos;