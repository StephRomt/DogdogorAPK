/**
 * ==========================================================
 * Componente: ModalConfirmacion
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente representa una ventana modal para
 * confirmar una acción realizada por el usuario.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/ModalConfirmacion.css';

/* ==========================================================
   COMPONENTE MODALCONFIRMACION
========================================================== */

/**
 * Muestra una ventana de confirmación.
 */
function ModalConfirmacion() {

    return (

        <section className="modal-fondo">

            <div className="modal">

                {/* Título */}
                <h2>Pedido registrado</h2>

                {/* Mensaje */}
                <p>

                    El pedido fue registrado correctamente.

                </p>

                {/* Botón */}
                <button>

                    Aceptar

                </button>

            </div>

        </section>

    );

}

/* Exporta el componente */
export default ModalConfirmacion;