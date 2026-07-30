/**
 * ==========================================================
 * Componente: Header
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Este componente muestra el encabezado principal de la
 * aplicación.
 * ==========================================================
 */

import '../styles/Header.css';

function Header() {

  return (

    <header>

      {/* Nombre de la aplicación */}
      <h1>🐶 Dogdogorweb</h1>

      {/* Descripción */}
      <p>Sistema de Gestión de Clientes y Pedidos</p>

    </header>

  );

}

export default Header;