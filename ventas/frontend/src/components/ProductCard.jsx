import React from 'react';
import { useCart } from '../context/CartContext';

const ProductCard = ({ product }) => {
  const { addToCart, selectSize, getSelectedSize, getStockDisponible, estaAgotado, MAX_POR_PRODUCTO } = useCart();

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

  const handleSizeChange = (size) => {
    selectSize(product.id, size);
  };

  return (
    <div className="product-card">
      <div className="product-image-container" style={{ position: 'relative' }}>
        {agotado && (
          <div style={{
            position: 'absolute', top: '10px', right: '10px',
            background: '#ef4444', color: '#fff', fontSize: '11px',
            fontWeight: '700', padding: '3px 10px', borderRadius: '12px', zIndex: 1
          }}>Sin stock</div>
        )}
        {pocasUnidades && !agotado && (
          <div style={{
            position: 'absolute', top: '10px', right: '10px',
            background: '#f97316', color: '#fff', fontSize: '11px',
            fontWeight: '700', padding: '3px 10px', borderRadius: '12px', zIndex: 1
          }}>Últimas {stockDisponible}</div>
        )}
        <img
          src={product.imagen}
          alt={product.nombre}
          className="product-img"
          style={{ filter: agotado ? 'grayscale(100%) opacity(0.5)' : 'none' }}
          onError={(e) => { e.target.src = '/img/logo.PNG'; }}
        />
      </div>

      <div className="product-info">
        <div className="product-code">{product.codigo}</div>
        <h3 className="product-name">{product.nombre}</h3>
        <p className="product-desc">{product.descripcion}</p>

        {stockDisponible !== null && (
          <p style={{
            fontSize: '12px', fontWeight: '600', margin: '4px 0',
            color: agotado ? '#ef4444' : pocasUnidades ? '#f97316' : '#16a34a'
          }}>
            {agotado ? '● Sin disponibilidad'
              : pocasUnidades ? `● Quedan ${stockDisponible} unidades`
              : '● Disponible'}
          </p>
        )}

        <p style={{ fontSize: '11px', color: '#94a3b8', margin: '2px 0' }}>
          Máx. {MAX_POR_PRODUCTO} por pedido web
        </p>

        {product.tallas && !agotado && (
          <div className="product-sizes">
            <label>Talla:</label>
            <select
              className="size-select"
              value={selectedSize || ''}
              onChange={(e) => handleSizeChange(e.target.value)}
            >
              <option value="">Seleccionar</option>
              {product.tallas.map(talla => (
                <option key={talla} value={talla}>{talla}</option>
              ))}
            </select>
          </div>
        )}

        <div className="product-footer">
          <div className="product-price">${product.precio.toLocaleString()}</div>
          <button
            className="add-btn"
            onClick={handleAddToCart}
            disabled={agotado}
            style={{
              background: agotado ? '#94a3b8' : '#0891b2',
              cursor: agotado ? 'not-allowed' : 'pointer'
            }}
          >
            <i className="fas fa-shopping-cart"></i>
            {agotado ? 'Sin stock' : 'Agregar'}
          </button>
        </div>
      </div>
    </div>
  );
};

export default ProductCard;
