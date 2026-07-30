/**
 * ==========================================================
 * Componente: ListaClientes
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente muestra la lista de clientes
 * registrados en el sistema utilizando información
 * almacenada en un archivo externo.
 * ==========================================================
 */

/* ==========================================================
   IMPORTACIÓN DE ESTILOS
========================================================== */

import '../styles/ListaClientes.css';

/* ==========================================================
   IMPORTACIÓN DE DATOS
========================================================== */

/* Lista de clientes */
import clientes from '../data/clientes';

/* ==========================================================
   COMPONENTE LISTACLIENTES
========================================================== */

/**
 * Muestra una tabla con los clientes registrados.
 */
function ListaClientes() {

    return (

        <section className="lista-clientes">

            {/* Título */}
            <h2>Clientes Registrados</h2>

            {/* Tabla */}
            <table>

                <thead>

                    <tr>

                        <th>Nombre</th>
                        <th>Correo</th>
                        <th>Teléfono</th>

                    </tr>

                </thead>

                <tbody>

                    {clientes.map((cliente) => (

                        <tr key={cliente.id}>

                            <td>{cliente.nombre}</td>

                            <td>{cliente.correo}</td>

                            <td>{cliente.telefono}</td>

                        </tr>

                    ))}

                </tbody>

            </table>

        </section>

    );

}

export default ListaClientes;