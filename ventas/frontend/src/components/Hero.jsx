  import React from 'react';
  import { Link } from 'react-router-dom';
 



 const Hero = () => {
     return (
      <section className="hero">
         <h2>Equipamiento Náutico Profesional</h2>
         <p>Todo lo que necesitas para tu navegación segura</p>
         <a href="catalogo.html" className="catalog-btn">
         <i className="fas fa-book"></i>
         Ver Catálogo
       </a>
     </section>
     );
   };

   export default Hero;

