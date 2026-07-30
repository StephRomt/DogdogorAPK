/**
 * ==========================================================
 * Componente: Footer
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente muestra el pie de página de la aplicación.
 * Contiene información general del sistema.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/Footer.css';

/* ==========================================================
   COMPONENTE FOOTER
========================================================== */

function Footer() {

    return (

        <footer className="footer">

            <p>

                © 2026 Dogdogorweb | Sistema de Gestión de Clientes y Pedidos

            </p>

            <p>

                Desarrollado por Stephany Romero Toro

            </p>

        </footer>

    );

}

export default Footer;