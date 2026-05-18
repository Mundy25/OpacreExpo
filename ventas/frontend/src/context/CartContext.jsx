import React, { createContext, useContext, useState, useEffect } from 'react';

const CartContext = createContext();
const MAX_POR_PRODUCTO = 15;

export const useCart = () => {
  const context = useContext(CartContext);
  if (!context) throw new Error('useCart debe usarse dentro de CartProvider');
  return context;
};

export const CartProvider = ({ children }) => {
  const [cart, setCart] = useState([]);
  const [cartVisible, setCartVisible] = useState(false);
  const [selectedSizes, setSelectedSizes] = useState({});
  const [stockData, setStockData] = useState({});   // stock real por código de producto

  // Cargar carrito guardado
  useEffect(() => {
    const saved = localStorage.getItem('cart');
    if (saved) setCart(JSON.parse(saved));
  }, []);

  useEffect(() => {
    localStorage.setItem('cart', JSON.stringify(cart));
  }, [cart]);

  /**
   * Carga el stock real desde produccion-backend.
   * El catálogo lo llama al montar el componente de productos.
   */
  const cargarStock = async () => {
    try {
      const PROD_URL = import.meta.env.VITE_PROD_URL || 'http://localhost:8081';
      const res = await fetch(`${PROD_URL}/api/productos`);
      if (res.ok) {
        const productos = await res.json();
        const mapa = {};
        productos.forEach(p => {
          mapa[p.codigo] = p.stockDisponibleWeb ?? 0;
        });
        setStockData(mapa);
      }
    } catch (e) {
      console.warn('No se pudo cargar el stock desde producción:', e.message);
    }
  };

  const getStockDisponible = (codigo) => stockData[codigo] ?? null;

  const estaAgotado = (codigo) => {
    const stock = getStockDisponible(codigo);
    return stock !== null && stock <= 0;
  };

  /**
   * Agrega un producto al carrito.
   * Valida:
   * 1. Que no supere el stock disponible para web
   * 2. Que no supere el máximo de 15 unidades por producto
   */
  const addToCart = (product, size = null) => {
    const stockDisponible = getStockDisponible(product.codigo);
    
    setCart(prevCart => {
      const existing = prevCart.find(i => i.id === product.id && i.talla === size);
      const cantidadActual = existing ? existing.cantidad : 0;
      const nuevaCantidad = cantidadActual + 1;

      // Validar tope de 15
      if (nuevaCantidad > MAX_POR_PRODUCTO) {
        alert(`Máximo ${MAX_POR_PRODUCTO} unidades por producto en pedidos web.\nPara pedidos mayores contáctenos directamente.`);
        return prevCart;
      }

      // Validar stock real si está disponible
      if (stockDisponible !== null && nuevaCantidad > stockDisponible) {
        alert(`Solo hay ${stockDisponible} unidades disponibles de este producto.`);
        return prevCart;
      }

      if (existing) {
        return prevCart.map(i =>
          i.id === product.id && i.talla === size
            ? { ...i, cantidad: nuevaCantidad }
            : i
        );
      }
      return [...prevCart, { ...product, cantidad: 1, talla: size }];
    });

    setSelectedSizes(prev => ({ ...prev, [product.id]: null }));
  };

  const removeFromCart = (id, talla = null) => {
    setCart(prev => prev.filter(i => !(i.id === id && i.talla === talla)));
  };

  const updateQuantity = (id, cantidad, talla = null, codigo = null) => {
    if (cantidad <= 0) {
      removeFromCart(id, talla);
      return;
    }

    // Validar tope
    if (cantidad > MAX_POR_PRODUCTO) {
      alert(`Máximo ${MAX_POR_PRODUCTO} unidades por producto en pedidos web.`);
      return;
    }

    // Validar stock real
    if (codigo) {
      const stockDisponible = getStockDisponible(codigo);
      if (stockDisponible !== null && cantidad > stockDisponible) {
        alert(`Solo hay ${stockDisponible} unidades disponibles de este producto.`);
        return;
      }
    }

    setCart(prev =>
      prev.map(i => i.id === id && i.talla === talla ? { ...i, cantidad } : i)
    );
  };

  const selectSize = (productId, size) => {
    setSelectedSizes(prev => ({ ...prev, [productId]: size }));
  };

  const getSelectedSize = (productId) => selectedSizes[productId] || null;
  const getCartItemsCount = () => cart.reduce((t, i) => t + i.cantidad, 0);
  const getCartTotal = () => cart.reduce((t, i) => t + (i.precio * i.cantidad), 0);
  const toggleCart = () => setCartVisible(prev => !prev);
  const clearCart = () => { setCart([]); setSelectedSizes({}); };

  return (
    <CartContext.Provider value={{
      cart, cartVisible, selectedSizes, stockData,
      addToCart, removeFromCart, updateQuantity,
      selectSize, getSelectedSize,
      getCartItemsCount, getCartTotal,
      toggleCart, clearCart,
      cargarStock, getStockDisponible, estaAgotado,
      MAX_POR_PRODUCTO,
    }}>
      {children}
    </CartContext.Provider>
  );
};
