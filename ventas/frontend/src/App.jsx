import React from 'react'
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom'
import { CartProvider } from './context/CartContext'
import { AuthProvider } from './context/AuthContext'
import Home from './pages/Home'
import Catalog from './pages/Catalog'
import Login from './pages/Login'
import Register from './pages/Register'
import './App.css'

function App() {
  return (
     <AuthProvider>
    <CartProvider>
      <Router>
        <div className="App">
          <Routes>
            {/* Rutas públicas de autenticación */}
                          <Route path="/login" element={<Login />} />
                          <Route path="/registro" element={<Register />} />


                          <Route path="/" element={<Home />} />
                          <Route path="/catalogo" element={<Catalog />} />


                          <Route path="*" element={<Navigate to="/" replace />} />
          </Routes>
        </div>
      </Router>
    </CartProvider>
    </AuthProvider>
  )
}

export default App