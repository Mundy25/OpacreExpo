import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import '../components/Auth.css';

const Register = () => {
  const [formData, setFormData] = useState({
    nombre: '',
    apellido: '',
    identificacion: '',
    email: '',
    password: '',
    telefono: '',
    direccion: '',
    departamento: '',
    ciudad: ''
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const { register, login } = useAuth();
  const navigate = useNavigate();


  const departamentos = ["Bogotá", "Antioquia", "Valle del Cauca", "Atlántico", "Bolívar"];
  const ciudades = ["Bogotá", "Medellín", "Cali", "Barranquilla", "Cartagena"];

  const handleChange = (e) => {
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

      const result = await register(formData);
      if (result.success) {
        // Después del registro, hacer login automático
        const loginResult = await login(formData.email, formData.password);
        if (loginResult.success) {
          navigate('/'); // Redirigir al home después del registro
        } else {
          setError('Registro exitoso, pero error al iniciar sesión');
        }
      } else {
        setError(result.error || 'Error en el registro');
      }
    } catch (err) {
      setError('Error de conexión con el servidor');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-card">
        <div className="auth-header">
          <h2 id="TF">Formulario de Registro</h2>
        </div>

        {error && (
          <div className="error-message">
            {error}
          </div>
        )}

        <form id="formulario" onSubmit={handleSubmit} className="auth-form">
          <div className="form-group">
            <label htmlFor="nombre">Nombre:</label>
            <input
              type="text"
              id="nombre"
              name="nombre"
              value={formData.nombre}
              onChange={handleChange}
              placeholder="Ingresa tu nombre"
              required
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="apellido">Apellido:</label>
            <input
              type="text"
              id="apellido"
              name="apellido"
              value={formData.apellido}
              onChange={handleChange}
              placeholder="Ingresa tu apellido"
              required
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="identificacion">Identificación:</label>
            <input
              type="text"
              id="identificacion"
              name="identificacion"
              value={formData.identificacion}
              onChange={handleChange}
              placeholder="Número de documento"
              required
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="email">Correo electrónico:</label>
            <input
              type="email"
              id="email"
              name="email"
              value={formData.email}
              onChange={handleChange}
              placeholder="Ingresa tu correo"
              required
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="password">Contraseña:</label>
            <input
              type="password"
              id="password"
              name="password"
              value={formData.password}
              onChange={handleChange}
              placeholder="Crea una contraseña"
              required
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="telefono">Teléfono:</label>
            <input
              type="text"
              id="telefono"
              name="telefono"
              value={formData.telefono}
              onChange={handleChange}
              placeholder="Ingresa tu número"
              required
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="direccion">Dirección:</label>
            <input
              type="text"
              id="direccion"
              name="direccion"
              value={formData.direccion}
              onChange={handleChange}
              placeholder="Ingresa tu dirección"
              required
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="departamento">Departamento:</label>
            <input
              type="text"
              list="departamentos"
              id="departamento"
              name="departamento"
              value={formData.departamento}
              onChange={handleChange}
              placeholder="Ingresa tu departamento"
              required
              disabled={loading}
            />
            <datalist id="departamentos">
              {departamentos.map((depto, index) => (
                <option key={index} value={depto} />
              ))}
            </datalist>
          </div>

          <div className="form-group">
            <label htmlFor="ciudad">Ciudad:</label>
            <input
              type="text"
              list="ciudades"
              id="ciudad"
              name="ciudad"
              value={formData.ciudad}
              onChange={handleChange}
              placeholder="Ingresa tu ciudad"
              required
              disabled={loading}
            />
            <datalist id="ciudades">
              {ciudades.map((ciudad, index) => (
                <option key={index} value={ciudad} />
              ))}
            </datalist>
          </div>

          <input
            type="submit"
            value={loading ? "Registrando..." : "Registrar"}
            disabled={loading}
            className="auth-submit-btn"
          />

          <p className="auth-switch-text">
            ¿Ya tienes cuenta? <Link to="/login" className="auth-link">Inicia sesión aquí</Link>
          </p>
        </form>
      </div>
    </div>
  );
};

export default Register;