import React from 'react';
import Header from '../components/Header';
import Footer from '../components/Footer';
import CartSidebar from '../components/CartSidebar'; 


const Home = () => {
  return (
    <>
      <Header />
      
      <section className="hero">
        <h2>Equipamiento Náutico Profesional</h2>
        <p>Todo lo que necesitas para tu navegación segura</p>
        <a href="/catalogo" className="catalog-btn">
          <i className="fas fa-book"></i>
          Ver Catálogo
        </a>
      </section>

      <div className="section-title">
        <span>CONÓCENOS</span>
        <h2>EQUIPOS NAUTICOS YARLIS</h2>
      </div>

      <div className="about-content">
        <div className="about-text">
          <p>
            Somos una empresa colombiana con más de 15 años de experiencia, dedicada a la fabricación, 
            comercialización y suministro de productos de seguridad marítima en la ciudad de Cartagena. 
            Nos especializamos en ofrecer equipos náuticos de la más alta calidad, garantizando la seguridad 
            y confiabilidad que nuestros clientes necesitan para sus embarcaciones.
          </p>
        </div>

        <div className="about-image">
          <img src="/img/logo.PNG" alt="Equipos Náuticos Yarlís" />
        </div>
      </div>

      <Footer />
      <CartSidebar />
    </>
  );
};

export default Home;