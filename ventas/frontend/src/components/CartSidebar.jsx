import React from 'react';
import { useCart } from '../context/CartContext';

const CartSidebar = ({ onCheckout }) => {
  const {
    cart, cartVisible, toggleCart,
    removeFromCart, updateQuantity,
    getCartTotal, clearCart,
    getStockDisponible, MAX_POR_PRODUCTO,
  } = useCart();

  if (!cartVisible) return null;

  const total = getCartTotal();

  return (
    <div style={styles.overlay} onClick={toggleCart}>
      <div style={styles.sidebar} onClick={e => e.stopPropagation()}>

        <div style={styles.header}>
          <h3 style={styles.titulo}>🛒 Tu carrito</h3>
          <button style={styles.cerrar} onClick={toggleCart}>✕</button>
        </div>

        {cart.length === 0 ? (
          <div style={styles.vacio}>
            <p>Tu carrito está vacío</p>
          </div>
        ) : (
          <>
            <div style={styles.items}>
              {cart.map((item, idx) => {
                const stockDisponible = getStockDisponible(item.codigo);
                const topMaximo = Math.min(
                  MAX_POR_PRODUCTO,
                  stockDisponible !== null ? stockDisponible : MAX_POR_PRODUCTO
                );

                return (
                  <div key={idx} style={styles.item}>
                    <img src={item.imagen} alt={item.nombre} style={styles.img} />
                    <div style={styles.info}>
                      <p style={styles.nombre}>{item.nombre}</p>
                      {item.talla && <p style={styles.talla}>Talla: {item.talla}</p>}
                      <p style={styles.precio}>${(item.precio * item.cantidad).toLocaleString()}</p>

                      {/* Indicador de stock */}
                      {stockDisponible !== null && (
                        <p style={{
                          fontSize: '11px',
                          color: stockDisponible <= 5 ? '#e74c3c' : '#27ae60',
                          margin: '2px 0',
                        }}>
                          {stockDisponible <= 0
                            ? '⚠️ Sin stock'
                            : stockDisponible <= 5
                              ? `⚠️ Últimas ${stockDisponible} unidades`
                              : `✓ En stock`
                          }
                        </p>
                      )}

                      {/* Tope de 15 */}
                      {item.cantidad >= MAX_POR_PRODUCTO && (
                        <p style={{ fontSize: '11px', color: '#e67e22', margin: '2px 0' }}>
                          Máximo {MAX_POR_PRODUCTO} por pedido web
                        </p>
                      )}

                      <div style={styles.controles}>
                        <button
                          style={styles.btn}
                          onClick={() => updateQuantity(item.id, item.cantidad - 1, item.talla, item.codigo)}
                        >−</button>
                        <span style={styles.cantidad}>{item.cantidad}</span>
                        <button
                          style={{
                            ...styles.btn,
                            opacity: item.cantidad >= topMaximo ? 0.4 : 1,
                            cursor: item.cantidad >= topMaximo ? 'not-allowed' : 'pointer',
                          }}
                          onClick={() => updateQuantity(item.id, item.cantidad + 1, item.talla, item.codigo)}
                          disabled={item.cantidad >= topMaximo}
                        >+</button>
                        <button
                          style={{ ...styles.btn, color: '#e74c3c', marginLeft: '8px' }}
                          onClick={() => removeFromCart(item.id, item.talla)}
                        >🗑</button>
                      </div>
                    </div>
                  </div>
                );
              })}
            </div>

            <div style={styles.footer}>
              <div style={styles.totalRow}>
                <span>Total:</span>
                <strong>${total.toLocaleString()}</strong>
              </div>
              <p style={styles.nota}>
                📦 Máx. {MAX_POR_PRODUCTO} unidades por producto en pedidos web
              </p>
              <button style={styles.btnComprar} onClick={onCheckout}>
                Finalizar compra
              </button>
              <button style={styles.btnVaciar} onClick={clearCart}>
                Vaciar carrito
              </button>
            </div>
          </>
        )}
      </div>
    </div>
  );
};

const styles = {
  overlay: { position: 'fixed', inset: 0, background: 'rgba(0,0,0,0.45)', zIndex: 1000 },
  sidebar: {
    position: 'absolute', right: 0, top: 0, bottom: 0, width: '360px',
    background: '#fff', display: 'flex', flexDirection: 'column',
    boxShadow: '-4px 0 20px rgba(0,0,0,0.15)',
  },
  header: {
    display: 'flex', justifyContent: 'space-between', alignItems: 'center',
    padding: '16px 20px', borderBottom: '1px solid #eee', background: '#1a3a5c',
  },
  titulo: { margin: 0, color: '#fff', fontSize: '18px' },
  cerrar: { background: 'none', border: 'none', color: '#fff', fontSize: '20px', cursor: 'pointer' },
  vacio: { flex: 1, display: 'flex', alignItems: 'center', justifyContent: 'center', color: '#999' },
  items: { flex: 1, overflowY: 'auto', padding: '12px' },
  item: { display: 'flex', gap: '12px', padding: '12px 0', borderBottom: '1px solid #f0f0f0' },
  img: { width: '70px', height: '70px', objectFit: 'contain', borderRadius: '6px', background: '#f8f8f8' },
  info: { flex: 1 },
  nombre: { margin: '0 0 2px', fontSize: '13px', fontWeight: '600' },
  talla: { margin: '0 0 2px', fontSize: '12px', color: '#666' },
  precio: { margin: '0 0 4px', fontSize: '14px', color: '#1a3a5c', fontWeight: '700' },
  controles: { display: 'flex', alignItems: 'center', gap: '6px', marginTop: '6px' },
  btn: {
    width: '28px', height: '28px', border: '1px solid #ddd',
    borderRadius: '6px', background: '#f5f5f5', cursor: 'pointer', fontSize: '16px',
  },
  cantidad: { fontSize: '15px', fontWeight: '600', minWidth: '24px', textAlign: 'center' },
  footer: { padding: '16px 20px', borderTop: '1px solid #eee', background: '#f9f9f9' },
  totalRow: {
    display: 'flex', justifyContent: 'space-between',
    fontSize: '18px', marginBottom: '8px',
  },
  nota: { fontSize: '11px', color: '#888', margin: '0 0 12px', textAlign: 'center' },
  btnComprar: {
    width: '100%', padding: '12px', background: '#1a3a5c', color: '#fff',
    border: 'none', borderRadius: '8px', fontSize: '15px', fontWeight: '700',
    cursor: 'pointer', marginBottom: '8px',
  },
  btnVaciar: {
    width: '100%', padding: '10px', background: 'none', color: '#999',
    border: '1px solid #ddd', borderRadius: '8px', fontSize: '13px', cursor: 'pointer',
  },
};

export default CartSidebar;
