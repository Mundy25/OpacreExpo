import React, { useEffect, useState } from 'react';
import Header from '../components/Header';
import ProductGrid from '../components/ProductGrid';
import Footer from '../components/Footer';
import CartSidebar from '../components/CartSidebar';
import { useCart } from '../context/CartContext';

const Catalog = () => {
  const { cargarStock } = useCart();
  const [cargando, setCargando] = useState(true);

  useEffect(() => {
    cargarStock().finally(() => setCargando(false));
  }, []);

  return (
    <>
      <Header />

      <section className="catalog-hero">
        <div className="container">
          <h1>Nuestro Catálogo</h1>
          <p>
            {cargando
              ? 'Consultando disponibilidad...'
              : 'Productos náuticos de la más alta calidad'}
          </p>
        </div>
      </section>

      <div className="container">
        <div id="productos">
          <ProductGrid />
        </div>
      </div>

      <Footer />
      <CartSidebar />
    </>
  );
};

export default Catalog;
