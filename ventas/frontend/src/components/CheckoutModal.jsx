import React, { useState } from 'react';
import { useAuth } from '../context/AuthContext';
import './CheckoutModal.css';

const CheckoutModal = ({ isOpen, onClose, onSuccess, cartTotal }) => {
  const [isLogin, setIsLogin] = useState(true);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [formData, setFormData] = useState({
    email: '',
    password: '',
    nombre: '',
    apellido: '',
    identificacion: '',
    telefono: '',
    direccion: '',
    departamento: '',
    ciudad: ''
  });

  const { login, register } = useAuth();

  const handleInputChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
    setError('');
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');

    try {
      if (isLogin) {
        // Login
        const result = await login(formData.email, formData.password);
        if (result.success) {
          onSuccess(result.user);  // Bug 8 fix: pasar usuario fresco
          onClose();
        } else {
          setError(result.error || 'Error al iniciar sesión');
        }
      } else {
        // Registro - Enviar datos en el formato correcto
        const registerData = {
          nombre: formData.nombre,
          apellido: formData.apellido,
          identificacion: formData.identificacion,
          email: formData.email,
          password: formData.password,
          telefono: formData.telefono,
          direccion: formData.direccion,
          departamento: formData.departamento,
          ciudad: formData.ciudad
        };

        console.log(' Datos de registro desde modal:', registerData);

        const result = await register(registerData);
        if (result.success) {
          // Después del registro, hacer login automático
          const loginResult = await login(formData.email, formData.password);
          if (loginResult.success) {
            onSuccess(loginResult.user);  // Bug 8 fix: pasar usuario fresco
            onClose();
          } else {
            setError('Registro exitoso, pero error al iniciar sesión');
          }
        } else {
          setError(result.error || 'Error en el registro');
        }
      }
    } catch (err) {
      console.error('Error en checkout:', err);
      setError('Error de conexión con el servidor');
    } finally {
      setLoading(false);
    }
  };

  if (!isOpen) return null;

  return (
    <div className="modal-overlay">
      <div className="checkout-modal">
        <div className="modal-header">
          <h2>{isLogin ? 'Iniciar Sesión' : 'Crear Cuenta'}</h2>
          <button className="close-btn" onClick={onClose}>×</button>
        </div>

        <div className="modal-body">
          <div className="checkout-summary">
            <h3>Resumen de Compra</h3>
            <p className="total-amount">${cartTotal.toFixed(2)}</p>
            <p className="auth-message">
              {isLogin
                ? 'Ingresa a tu cuenta para finalizar la compra'
                : 'Crea una cuenta para completar tu pedido'
              }
            </p>
          </div>

          {error && (
            <div className="error-message">
              {error}
            </div>
          )}

          <form onSubmit={handleSubmit} className="auth-form">
            {!isLogin && (
              <>
                <div className="form-group">
                  <label>Nombre *</label>
                  <input
                    type="text"
                    name="nombre"
                    value={formData.nombre}
                    onChange={handleInputChange}
                    placeholder="Ingresa tu nombre"
                    required={!isLogin}
                    disabled={loading}
                  />
                </div>

                <div className="form-group">
                  <label>Apellido *</label>
                  <input
                    type="text"
                    name="apellido"
                    value={formData.apellido}
                    onChange={handleInputChange}
                    placeholder="Ingresa tu apellido"
                    required={!isLogin}
                    disabled={loading}
                  />
                </div>

                <div className="form-group">
                  <label>Identificación *</label>
                  <input
                    type="text"
                    name="identificacion"
                    value={formData.identificacion}
                    onChange={handleInputChange}
                    placeholder="Número de documento"
                    required={!isLogin}
                    disabled={loading}
                  />
                </div>

                <div className="form-group">
                  <label>Teléfono *</label>
                  <input
                    type="tel"
                    name="telefono"
                    value={formData.telefono}
                    onChange={handleInputChange}
                    placeholder="Ingresa tu número"
                    required={!isLogin}
                    disabled={loading}
                  />
                </div>

                <div className="form-group">
                  <label>Dirección *</label>
                  <input
                    type="text"
                    name="direccion"
                    value={formData.direccion}
                    onChange={handleInputChange}
                    placeholder="Ingresa tu dirección"
                    required={!isLogin}
                    disabled={loading}
                  />
                </div>

                <div className="form-group">
                  <label>Departamento *</label>
                  <input
                    type="text"
                    name="departamento"
                    list="departamentos"
                    value={formData.departamento}
                    onChange={handleInputChange}
                    placeholder="Selecciona tu departamento"
                    required={!isLogin}
                    disabled={loading}
                  />
                  <datalist id="departamentos">
                    <option value="Bogotá" />
                    <option value="Antioquia" />
                    <option value="Valle del Cauca" />
                    <option value="Atlántico" />
                    <option value="Bolívar" />
                  </datalist>
                </div>

                <div className="form-group">
                  <label>Ciudad *</label>
                  <input
                    type="text"
                    name="ciudad"
                    list="ciudades"
                    value={formData.ciudad}
                    onChange={handleInputChange}
                    placeholder="Selecciona tu ciudad"
                    required={!isLogin}
                    disabled={loading}
                  />
                  <datalist id="ciudades">
                    <option value="Bogotá" />
                    <option value="Medellín" />
                    <option value="Cali" />
                    <option value="Barranquilla" />
                    <option value="Cartagena" />
                  </datalist>
                </div>
              </>
            )}

            <div className="form-group">
              <label>Email *</label>
              <input
                type="email"
                name="email"
                value={formData.email}
                onChange={handleInputChange}
                placeholder="Ingresa tu correo"
                required
                disabled={loading}
              />
            </div>

            <div className="form-group">
              <label>Contraseña *</label>
              <input
                type="password"
                name="password"
                value={formData.password}
                onChange={handleInputChange}
                placeholder="Mínimo 6 caracteres"
                required
                minLength="6"
                disabled={loading}
              />
            </div>

            <button
              type="submit"
              className="submit-btn"
              disabled={loading}
            >
              {loading ? 'Procesando...' : (isLogin ? 'Iniciar Sesión' : 'Crear Cuenta y Continuar')}
            </button>
          </form>

          <div className="auth-switch">
            <p>
              {isLogin ? '¿No tienes cuenta?' : '¿Ya tienes cuenta?'}
              <button
                type="button"
                className="switch-btn"
                onClick={() => {
                  setIsLogin(!isLogin);
                  setError('');
                }}
                disabled={loading}
              >
                {isLogin ? 'Regístrate' : 'Inicia Sesión'}
              </button>
            </p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default CheckoutModal;