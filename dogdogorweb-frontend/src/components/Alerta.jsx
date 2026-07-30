/**
 * ==========================================================
 * Componente: Alerta
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente muestra un mensaje de alerta al usuario.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/Alerta.css';

/* ==========================================================
   COMPONENTE ALERTA
========================================================== */

/**
 * Muestra un mensaje de alerta.
 */
function Alerta() {

    return (

        <section className="alerta">

            ⚠️ Debe completar todos los campos del formulario.

        </section>

    );

}

/* Exporta el componente */
export default Alerta;