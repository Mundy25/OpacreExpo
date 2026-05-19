import React from 'react';

const Footer = () => {
  return (
    <footer id="contacto">
      <div className="footer-container">
        <div className="footer-grid">
          <div className="footer-section">
            <div className="footer-logo">
              <i className="fas fa-anchor"></i>
              <h3>EQUIPOS NAUTICOS YARLIS</h3>
            </div>
            <p className="footer-text">Tu aliado en equipamiento náutico profesional</p>
          </div>
          <div className="footer-section">
            <h3>Contacto</h3>
            <div className="contact-item">
              <i className="fas fa-phone"></i>
              <span>+57 300 123 4567</span>
            </div>
            <div className="contact-item">
              <i className="fas fa-envelope"></i>
              <span>ventas@eny.com</span>
            </div>
            <div className="contact-item">
              <i className="fas fa-map-marker-alt"></i>
              <span>Cartagena, Colombia</span>
            </div>
          </div>
          <div className="footer-section">
            <h3>Horario</h3>
            <p className="footer-text">Lunes a Viernes: 8:00 AM - 6:00 PM</p>
            <p className="footer-text">Sábados: 9:00 AM - 2:00 PM</p>
          </div>
        </div>
        <div className="footer-bottom">
          <p>&copy; 2025 Equipos Náuticos Yarlís. Todos los derechos reservados.</p>
        </div>
      </div>
    </footer>
  );
};

export default Footer;
