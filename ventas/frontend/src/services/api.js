const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8082';
const PROD_URL = import.meta.env.VITE_PROD_URL || 'http://localhost:8081';

const getToken = () => localStorage.getItem('jwtToken');

const headers = (extra = {}) => ({
  'Content-Type': 'application/json',
  ...extra,
  ...(getToken() && { Authorization: `Bearer ${getToken()}` }),
});

export const api = {
  // ── Auth ────────────────────────────────────────────────────────────────────
  login: (email, password) =>
    fetch(`${API_URL}/api/auth/login`, {
      method: 'POST',
      headers: headers(),
      body: JSON.stringify({ email, password }),
    }),

  register: (userData) =>
    fetch(`${API_URL}/api/auth/register`, {
      method: 'POST',
      headers: headers(),
      body: JSON.stringify(userData),
    }),

  // ── Catálogo — stock real desde producción ──────────────────────────────────
  /**
   * Obtiene el catálogo completo con stock real desde produccion-backend.
   * stockDisponibleWeb = cantidad - stockMinimoReserva
   */
  obtenerCatalogo: () =>
    fetch(`${PROD_URL}/api/productos`),

  // ── Pedidos ─────────────────────────────────────────────────────────────────
  /**
   * Crea un pedido web.
   * ventas-backend valida tope de 15 unidades y descuenta stock en producción.
   * Si hay error de stock o tope, retorna { success: false, error: "..." }
   */
  crearPedido: (orderData) =>
    fetch(`${API_URL}/api/pedidos`, {
      method: 'POST',
      headers: headers(),
      body: JSON.stringify(orderData),
    }),

  obtenerPedidos: () =>
    fetch(`${API_URL}/api/pedidos`, { headers: headers() }),
};

export default api;
