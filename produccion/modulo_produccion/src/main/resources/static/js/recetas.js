document.addEventListener("DOMContentLoaded", () => {
  const productoSelect = document.getElementById("producto");
  const insumoSelect = document.getElementById("insumo");
  const cantidadInput = document.getElementById("cantidad");
  const btnAgregar = document.getElementById("btnAgregar");
  const tablaInsumos = document.querySelector("#tablaInsumos tbody");
  const btnGuardar = document.getElementById("btnGuardar");
  const tablaRecetas = document.querySelector("#tablaRecetas tbody");

  let insumosSeleccionados = [];
  let recetas = [];


  btnAgregar.addEventListener("click", () => {
    const insumo = insumoSelect.value;
    const cantidad = cantidadInput.value;

    if (!insumo || !cantidad) {
      alert("Seleccione un insumo y cantidad válida.");
      return;
    }

    const id = insumosSeleccionados.length + 1;
    insumosSeleccionados.push({ id, insumo, cantidad });

    actualizarTablaInsumos();


    insumoSelect.value = "";
    cantidadInput.value = "";
  });


  function actualizarTablaInsumos() {
    tablaInsumos.innerHTML = "";
    insumosSeleccionados.forEach(({ id, insumo, cantidad }) => {
      const fila = document.createElement("tr");
      fila.innerHTML = `
        <td>${id}</td>
        <td>${insumo}</td>
        <td>${cantidad}</td>
        <td><button class="btn-eliminar">Eliminar</button></td>
      `;
      fila.querySelector(".btn-eliminar").addEventListener("click", () => {
        insumosSeleccionados = insumosSeleccionados.filter(i => i.id !== id);
        actualizarTablaInsumos();
      });
      tablaInsumos.appendChild(fila);
    });
  }


  btnGuardar.addEventListener("click", () => {
    const producto = productoSelect.value;
    if (!producto || insumosSeleccionados.length === 0) {
      alert("Seleccione un producto y agregue al menos un insumo.");
      return;
    }

    insumosSeleccionados.forEach(insumo => {
      recetas.push({
        producto,
        insumo: insumo.insumo,
        cantidad: insumo.cantidad
      });
    });

    insumosSeleccionados = [];
    actualizarTablaInsumos();
    actualizarTablaRecetas();
    alert("Receta guardada correctamente.");
  });


  function actualizarTablaRecetas() {
    tablaRecetas.innerHTML = "";
    recetas.forEach(({ producto, insumo, cantidad }, index) => {
      const fila = document.createElement("tr");
      fila.innerHTML = `
        <td>${producto}</td>
        <td>${insumo}</td>
        <td>${cantidad}</td>
        <td><button class="btn-eliminar">Eliminar</button></td>
      `;
      fila.querySelector(".btn-eliminar").addEventListener("click", () => {
        recetas.splice(index, 1);
        actualizarTablaRecetas();
      });
      tablaRecetas.appendChild(fila);
    });
  }
});