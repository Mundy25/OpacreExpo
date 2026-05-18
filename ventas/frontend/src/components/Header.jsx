
import React from 'react';
import { Link, useLocation , useNavigate} from 'react-router-dom';
import { useCart } from '../context/CartContext';
import { useAuth } from '../context/AuthContext';

const Header = () => {
  const { toggleCart, getCartItemsCount } = useCart();
  const { user, isAuthenticated, logout } = useAuth();
  const location = useLocation();
  const navigate = useNavigate();

  const isCatalogPage = location.pathname === '/catalogo';

  const handleLogout = () => {
      logout();
      navigate('/');
    };

  return (
    <header className="header-container">
      <div className="logo">
        <Link to="/">
          <img src="/img/logo.PNG" className="logo-img" alt="Equipos Náuticos Yarlis" />
        </Link>
      </div>
      
      <nav>
        {isCatalogPage ? (
          <>
            <Link to="/">Inicio</Link>
            <Link to="/catalogo">Productos</Link>
            <a href="#contacto">Contacto</a>
          </>
        ) : (
          <>
            <a href="#productos">Productos</a>
            <a href="#productos">Categoría</a>
            <a href="#contacto">Contacto</a>
          </>
        )}
      </nav>
      
{ /*     <div className="header-actions">
        {isCatalogPage && (
          <div id="userSection" style={{ display: 'flex', alignItems: 'center', gap: '1rem', marginRight: '1rem' }}>
            <Link to="/inicioSesion" style={{ color: 'white', textDecoration: 'none', fontWeight: '500' }}>
              Iniciar Sesión
            </Link>
          </div>
        )}
 */}

        <div className="header-actions">
                {isCatalogPage && (
                  <div id="userSection" style={{ display: 'flex', alignItems: 'center', gap: '1rem', marginRight: '1rem' }}>
                    {isAuthenticated ? (
                      <>
                        <span style={{ color: 'white', fontWeight: '500' }}>
                          Hola, {user?.nombre || user?.email}
                        </span>
                        <button
                          onClick={handleLogout}
                          style={{
                            color: 'white',
                            background: 'transparent',
                            border: '1px solid white',
                            padding: '0.5rem 1rem',
                            borderRadius: '5px',
                            cursor: 'pointer',
                            fontWeight: '500'
                          }}
                        >
                          Cerrar Sesión
                        </button>
                      </>
                    ) : (
                      <Link to="/login" style={{ color: 'white', textDecoration: 'none', fontWeight: '500' }}>
                        Iniciar Sesión
                      </Link>
                    )}
                  </div>
                )}


        <button className="cart-btn" onClick={toggleCart}>
          <img src="/img/carrito.svg" className="carrito-icon" alt="Carrito" />
          {getCartItemsCount() > 0 && (
            <span className="cart-badge">
              {getCartItemsCount()}
            </span>
          )}
        </button>
      </div>
    </header>
  );
};

export default Header;