/**
 * ==========================================================
 * Componente: Navbar
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente muestra el menú principal de navegación.
 * Permite cambiar entre las diferentes secciones
 * de la aplicación.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/Navbar.css';

/* ==========================================================
   COMPONENTE NAVBAR
========================================================== */

function Navbar({ cambiarSeccion }) {

    return (

        <nav>

            <ul>

                <li onClick={() => cambiarSeccion("inicio")}>Inicio</li>

                <li onClick={() => cambiarSeccion("productos")}>Productos</li>

                <li onClick={() => cambiarSeccion("pedidos")}>Pedidos</li>

                <li onClick={() => cambiarSeccion("nosotros")}>Nosotros</li>

                <li onClick={() => cambiarSeccion("contacto")}>Contacto</li>

                <li onClick={() => cambiarSeccion("cuenta")}>Mi Cuenta</li>

            </ul>

        </nav>

    );

}

export default Navbar;