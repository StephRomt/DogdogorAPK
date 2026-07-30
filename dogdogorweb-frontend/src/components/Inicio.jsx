/**
 * ==========================================================
 * Componente: Inicio
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Página principal de bienvenida de la aplicación.
 * Presenta un mensaje inicial y el catálogo de productos.
 * ==========================================================
 */

import '../styles/Inicio.css';

import CatalogoProductos from './CatalogoProductos';

function Inicio() {

    return (

        <>

            <section className="inicio">

                <h2>🐶 Bienvenido a Dogdogorweb</h2>

                <p>

                    Todo lo que tu mascota necesita en un solo lugar.

                </p>

                <div className="beneficios">

                    <div>

                        🚚

                        <h3>Envíos Rápidos</h3>

                        <p>Entregas seguras a domicilio.</p>

                    </div>

                    <div>

                        ⭐

                        <h3>Calidad Garantizada</h3>

                        <p>Productos seleccionados para tus mascotas.</p>

                    </div>

                    <div>

                        ❤️

                        <h3>Atención Personalizada</h3>

                        <p>Siempre dispuestos a ayudarte.</p>

                    </div>

                </div>

            </section>

            <CatalogoProductos />

        </>

    );

}

export default Inicio;