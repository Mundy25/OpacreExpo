import React, { useState } from 'react';
import { useCart } from '../context/CartContext';
import { useAuth } from '../context/AuthContext';
import CheckoutModal from './CheckoutModal';

const CartSidebar = () => {
  const {
    cart,
    cartVisible,
    toggleCart,
    removeFromCart,
    updateQuantity,
    getCartTotal,
    clearCart
  } = useCart();

  const [showCheckoutModal, setShowCheckoutModal] = useState(false);
  const { isAuthenticated, authFetch, user } = useAuth();

  const cartItems  = cart || [];
  const cartTotal  = getCartTotal();

  const handleCheckout = () => {
    if (cartItems.length === 0) { alert('Tu carrito está vacío'); return; }
    if (isAuthenticated) {
      createOrder(user);
    } else {
      setShowCheckoutModal(true);
    }
  };

  // Bug 8 fix: recibe el usuario directamente como parámetro en vez de
  // leerlo del estado (que puede ser null por la race condition post-login)
  const createOrder = async (currentUser) => {
    try {
      const u = currentUser || user;

      if (!u || !u.id) {
        alert('Error: datos de usuario no disponibles. Por favor, vuelve a iniciar sesión.');
        console.error('User recibido:', u);
        return;
      }

      console.log('✅ Usuario para orden:', u);

      const orderData = {
        clienteId:   u.id,
        usuarioId:   null,
        canal:       'web',
        fechaPedido: new Date().toISOString().split('T')[0],
        // Bug 7 fix: ahora user.direccion y user.ciudad llegan del backend
        direccionEnvio: {
          direccion: u.direccion || '',
          ciudad:    u.ciudad    || ''
        },
        detalles: cartItems.map(item => ({
          productoId:     item.codigo || String(item.id),
          nombre:         item.nombre,
          cantidad:       item.cantidad,
          precioUnitario: item.precio,
          subtotal:       item.precio * item.cantidad
        })),
        estadoProduccion: 'pendiente',
        factura: {
          subtotal: cartTotal,
          iva:      cartTotal * 0.19,
          total:    cartTotal * 1.19,
          detalles: cartItems.map(item => ({
            productoId:     item.codigo || String(item.id),
            cantidad:       item.cantidad,
            precioUnitario: item.precio
          }))
        }
      };

      console.log('📦 Enviando orderData:', orderData);

      const response = await authFetch('/pedidos', {
        method: 'POST',
        body:   JSON.stringify(orderData)
      });

      if (response.ok) {
        alert(`¡Orden creada exitosamente! Total: $${cartTotal.toLocaleString()}`);
        clearCart();
        toggleCart();
      } else {
        const errorText = await response.text();
        console.error('Error del servidor:', errorText);
        throw new Error('Error al crear la orden: ' + errorText.substring(0, 100));
      }
    } catch (error) {
      console.error('Error completo:', error);
      alert('Error al procesar la orden: ' + error.message);
    }
  };

  // Bug 8 fix: recibe el usuario fresco desde CheckoutModal → AuthContext.login()
  const handleAuthSuccess = (freshUser) => {
    createOrder(freshUser);
  };

  if (!cartVisible) return null;

  return (
    <>
      <div className="cart-overlay active" onClick={toggleCart}></div>

      <div className="cart-sidebar active">
        <div className="cart-header">
          <h2>Carrito de Compras</h2>
          <button className="close-btn" onClick={toggleCart}>×</button>
        </div>

        <div className="cart-content">
          {cartItems.length === 0 ? (
            <div className="cart-empty">El carrito está vacío</div>
          ) : (
            <>
              {cartItems.map((item, index) => (
                <div key={`${item.id}-${item.talla || 'no-talla'}-${index}`} className="cart-item">
                  <div className="cart-item-image">
                    <img
                      src={item.imagen}
                      alt={item.nombre}
                      onError={(e) => { e.target.src = '/img/logo.PNG'; }}
                    />
                  </div>
                  <div className="cart-item-details">
                    <div className="cart-item-header">
                      <div>
                        <div className="cart-item-name">{item.nombre}</div>
                        {item.talla && <div className="cart-item-size">Talla: {item.talla}</div>}
                      </div>
                      <button className="remove-btn" onClick={() => removeFromCart(item.id, item.talla)}>×</button>
                    </div>
                    <div className="cart-item-footer">
                      <div className="quantity-controls">
                        <button className="qty-btn" onClick={() => updateQuantity(item.id, item.cantidad - 1, item.talla)}>-</button>
                        <span>{item.cantidad}</span>
                        <button className="qty-btn" onClick={() => updateQuantity(item.id, item.cantidad + 1, item.talla)}>+</button>
                      </div>
                      <div className="product-price">
                        ${item.precio ? (item.precio * item.cantidad).toLocaleString() : '0'}
                      </div>
                    </div>
                  </div>
                </div>
              ))}

              <div className="cart-total">
                <div className="total-row">
                  <span>Total:</span>
                  <span className="total-price">${cartTotal.toLocaleString()}</span>
                </div>
                <button
                  className="checkout-btn"
                  onClick={handleCheckout}
                  disabled={cartItems.length === 0}
                >
                  {isAuthenticated ? 'Finalizar Compra' : 'Iniciar Sesión y Comprar'}
                </button>
              </div>
            </>
          )}
        </div>
      </div>

      <CheckoutModal
        isOpen={showCheckoutModal}
        onClose={() => setShowCheckoutModal(false)}
        onSuccess={handleAuthSuccess}
        cartTotal={cartTotal}
      />
    </>
  );
};

export default CartSidebar;