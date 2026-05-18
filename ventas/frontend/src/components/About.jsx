import React from 'react';

const About = () => {
  return (
    <section className="about-section">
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
          <p>
            Contamos con un amplio catálogo de productos certificados que cumplen con las normativas 
            internacionales de seguridad marítima. Nuestro compromiso es brindar soluciones integrales 
            para la industria náutica, respaldados por nuestra experiencia y el conocimiento profundo 
            del mercado local y regional.
          </p>
        </div>

        <div className="about-image">
          <img src="img/logo.PNG" alt="Equipos Náuticos Yarlís" />
        </div>
      </div>
    </section>
  );
};

export default About;