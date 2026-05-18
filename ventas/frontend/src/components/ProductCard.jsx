import React from 'react';
import { useCart } from '../context/CartContext';

const ProductCard = ({ product }) => {
  const {
    addToCart, selectSize, getSelectedSize,
    getStockDisponible, estaAgotado, MAX_POR_PRODUCTO,
  } = useCart();

  const selectedSize = getSelectedSize(product.id);
  const stockDisponible = getStockDisponible(product.codigo);
  const agotado = estaAgotado(product.codigo);
  const pocasUnidades = stockDisponible !== null && stockDisponible > 0 && stockDisponible <= 5;

  const handleAddToCart = () => {
    if (agotado) return;
    if (product.tallas && !selectedSize) {
      alert('Por favor selecciona una talla');
      return;
    }
    addToCart(product, selectedSize);
  };

  return (
    <div style={styles.card}>
      {/* Badge de stock */}
      {agotado && <div style={styles.badgeAgotado}>Sin stock</div>}
      {pocasUnidades && !agotado && (
        <div style={styles.badgePocas}>Últimas {stockDisponible}</div>
      )}

      <div style={styles.imgWrapper}>
        <img src={product.imagen} alt={product.nombre} style={{
          ...styles.img,
          filter: agotado ? 'grayscale(100%) opacity(0.5)' : 'none',
        }} />
      </div>

      <div style={styles.info}>
        <h3 style={styles.nombre}>{product.nombre}</h3>
        <p style={styles.descripcion}>{product.descripcion}</p>
        <p style={styles.precio}>${product.precio.toLocaleString()}</p>

        {/* Indicador de disponibilidad */}
        {stockDisponible !== null && (
          <p style={{
            fontSize: '12px',
            color: agotado ? '#e74c3c' : pocasUnidades ? '#e67e22' : '#27ae60',
            margin: '4px 0',
            fontWeight: '600',
          }}>
            {agotado
              ? '● Sin disponibilidad'
              : pocasUnidades
                ? `● Quedan ${stockDisponible} unidades`
                : '● Disponible'}
          </p>
        )}

        <p style={styles.nota}>Máx. {MAX_POR_PRODUCTO} por pedido web</p>

        {/* Selector de tallas */}
        {product.tallas && !agotado && (
          <div style={styles.tallas}>
            {product.tallas.map(t => (
              <button
                key={t}
                style={{
                  ...styles.talla,
                  background: selectedSize === t ? '#1a3a5c' : '#f0f0f0',
                  color: selectedSize === t ? '#fff' : '#333',
                }}
                onClick={() => selectSize(product.id, t)}
              >
                {t}
              </button>
            ))}
          </div>
        )}

        <button
          style={{
            ...styles.btnAgregar,
            background: agotado ? '#ccc' : '#1a3a5c',
            cursor: agotado ? 'not-allowed' : 'pointer',
          }}
          onClick={handleAddToCart}
          disabled={agotado}
        >
          {agotado ? 'Sin stock' : '🛒 Agregar al carrito'}
        </button>
      </div>
    </div>
  );
};

const styles = {
  card: {
    position: 'relative', background: '#fff', borderRadius: '12px',
    boxShadow: '0 2px 12px rgba(0,0,0,0.08)', overflow: 'hidden',
    display: 'flex', flexDirection: 'column',
    transition: 'transform 0.2s', cursor: 'default',
  },
  badgeAgotado: {
    position: 'absolute', top: '10px', right: '10px',
    background: '#e74c3c', color: '#fff', fontSize: '11px',
    fontWeight: '700', padding: '3px 8px', borderRadius: '12px', zIndex: 1,
  },
  badgePocas: {
    position: 'absolute', top: '10px', right: '10px',
    background: '#e67e22', color: '#fff', fontSize: '11px',
    fontWeight: '700', padding: '3px 8px', borderRadius: '12px', zIndex: 1,
  },
  imgWrapper: {
    height: '180px', background: '#f8f9fa',
    display: 'flex', alignItems: 'center', justifyContent: 'center',
  },
  img: { maxHeight: '160px', maxWidth: '100%', objectFit: 'contain' },
  info: { padding: '16px', display: 'flex', flexDirection: 'column', gap: '6px', flex: 1 },
  nombre: { margin: 0, fontSize: '15px', fontWeight: '700', color: '#1a3a5c' },
  descripcion: { margin: 0, fontSize: '12px', color: '#666', lineHeight: '1.4' },
  precio: { margin: 0, fontSize: '18px', fontWeight: '800', color: '#1a3a5c' },
  nota: { margin: 0, fontSize: '11px', color: '#aaa' },
  tallas: { display: 'flex', gap: '6px', flexWrap: 'wrap', marginTop: '4px' },
  talla: {
    padding: '4px 10px', border: 'none', borderRadius: '6px',
    fontSize: '12px', fontWeight: '600', cursor: 'pointer',
  },
  btnAgregar: {
    marginTop: 'auto', padding: '10px', color: '#fff', border: 'none',
    borderRadius: '8px', fontSize: '14px', fontWeight: '700',
  },
};

export default ProductCard;
