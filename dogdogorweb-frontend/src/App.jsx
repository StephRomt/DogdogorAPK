/**
 * ==========================================================
 * Archivo: App.jsx
 * Proyecto: Dogdogorweb
 * Autor: Stephany Romero Toro
 *
 * Descripción:
 * Componente principal de la aplicación.
 * Controla la navegación entre las diferentes
 * secciones del sistema.
 * ==========================================================
 */

import './App.css';

import { useState } from 'react';

import Header from './components/Header';
import Navbar from './components/Navbar';
import Inicio from './components/Inicio';
import CatalogoProductos from './components/CatalogoProductos';
import Footer from './components/Footer';
import FormCliente from './components/FormCliente';
import ListaClientes from './components/ListaClientes';
import FormPedidos from './components/FormPedidos';

function App() {

    const [seccion, setSeccion] = useState("inicio");

    return (

        <>

            <Header />

            <Navbar cambiarSeccion={setSeccion} />

            {seccion === "inicio" && <Inicio />}

            {seccion === "productos" && <CatalogoProductos />}

            {seccion === "pedidos" && <FormPedidos />}

            {seccion === "cuenta" && (

                <>

                    <FormCliente />

                    <ListaClientes />

                </>

            )}

            {seccion === "nosotros" && (

                <section className="pagina">

                    <h2>Nosotros</h2>

                    <p>

                        En Dogdogorweb trabajamos para ofrecer
                        productos de excelente calidad para
                        mejorar la vida de las mascotas.

                    </p>

                </section>

            )}

            {seccion === "contacto" && (

                <section className="pagina">

                    <h2>Contacto</h2>

                    <p>📧 contacto@dogdogorweb.com</p>

                    <p>📞 +57 300 123 4567</p>

                    <p>📍 Bogotá - Colombia</p>

                </section>

            )}

            <Footer />

        </>

    );

}

export default App;