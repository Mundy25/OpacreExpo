// Bug 9 fix: centralizar toda la lógica de llamadas a la API aquí

const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8082';

const getToken = () => localStorage.getItem('jwtToken');

const headers = (extra = {}) => ({
  'Content-Type': 'application/json',
  ...extra,
  ...(getToken() && { Authorization: `Bearer ${getToken()}` }),
});

export const api = {
  // Auth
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

  // Pedidos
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