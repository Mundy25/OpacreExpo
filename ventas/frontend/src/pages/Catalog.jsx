import React, { useEffect, useState } from 'react';
import { useCart } from '../context/CartContext';
import ProductCard from '../components/ProductCard';
import { productos as productosEstaticos } from '../data/products';

const Catalog = () => {
  const { cargarStock } = useCart();
  const [cargando, setCargando] = useState(true);

  useEffect(() => {
    // Carga stock real desde produccion-backend al abrir el catálogo
    cargarStock().finally(() => setCargando(false));
  }, []);

  return (
    <div style={styles.page}>
      <div style={styles.header}>
        <h1 style={styles.titulo}>Nuestros Productos</h1>
        <p style={styles.subtitulo}>Equipos de seguridad marítima certificados</p>
        {cargando && <p style={styles.cargando}>Consultando disponibilidad...</p>}
      </div>

      <div style={styles.grid}>
        {productosEstaticos.map(p => (
          <ProductCard key={p.id} product={p} />
        ))}
      </div>
    </div>
  );
};

const styles = {
  page: { padding: '32px 24px', maxWidth: '1200px', margin: '0 auto' },
  header: { textAlign: 'center', marginBottom: '32px' },
  titulo: { fontSize: '32px', color: '#1a3a5c', margin: '0 0 8px' },
  subtitulo: { color: '#666', fontSize: '16px', margin: '0 0 8px' },
  cargando: { color: '#888', fontSize: '13px', fontStyle: 'italic' },
  grid: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(260px, 1fr))',
    gap: '24px',
  },
};

export default Catalog;
