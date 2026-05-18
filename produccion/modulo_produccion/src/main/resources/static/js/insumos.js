document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("formInsumos");
  const tabla = document.querySelector("#tablaInsumos tbody");

  form.addEventListener("submit", (e) => {
    e.preventDefault();

    
    const codigo = document.getElementById("codigo").value.trim();
    const nombre = document.getElementById("nombre").value.trim();
    const precio = document.getElementById("precio").value.trim();
    const cantidad = document.getElementById("cantidad").value.trim();
    const estado = document.getElementById("estado").value;

    
    if (!codigo || !nombre || !precio || !cantidad || !estado) {
      alert("Por favor, completa todos los campos.");
      return;
    }

  
    const fila = document.createElement("tr");

    fila.innerHTML = `
      <td>${codigo}</td>
      <td>${nombre}</td>
      <td>$${parseFloat(precio).toLocaleString()}</td>
      <td>${cantidad}</td>
      <td>${estado}</td>
      <td><button class="btn-eliminar">Eliminar</button></td>
    `;

    
    tabla.appendChild(fila);

   
    form.reset();

   
    fila.querySelector(".btn-eliminar").addEventListener("click", () => {
      fila.remove();
    });
  });
});
