/**
 * ==========================================================
 * Componente: FormCliente
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente muestra un formulario para registrar
 * nuevos clientes en el sistema.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/FormCliente.css';

/* ==========================================================
   COMPONENTE FORMCLIENTE
========================================================== */

/**
 * Formulario para registrar clientes.
 */
function FormCliente() {

    return (

        <section className="formulario-cliente">

            {/* Título */}
            <h2>Registro de Clientes</h2>

            {/* Formulario */}
            <form>

                {/* Campo Nombre */}
                <label>Nombre completo</label>

                <input
                    type="text"
                    placeholder="Ingrese el nombre"
                />

                {/* Campo Correo */}
                <label>Correo electrónico</label>

                <input
                    type="email"
                    placeholder="Ingrese el correo"
                />

                {/* Campo Teléfono */}
                <label>Teléfono</label>

                <input
                    type="text"
                    placeholder="Ingrese el teléfono"
                />

                {/* Campo Dirección */}
                <label>Dirección</label>

                <input
                    type="text"
                    placeholder="Ingrese la dirección"
                />

                {/* Botón */}
                <button>

                    Registrar Cliente

                </button>

            </form>

        </section>

    );

}

/* Exporta el componente */
export default FormCliente;