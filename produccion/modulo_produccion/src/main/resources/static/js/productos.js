let productos = [];
let editIndex = -1;

const codigoInput = document.getElementById('codigo');
const nombreInput = document.getElementById('nombre');
const precioInput = document.getElementById('precio');
const cantidadInput = document.getElementById('cantidad');
const guardarProducto = document.getElementById('guardarProducto');
const productosTabla = document.getElementById('productosTabla');

guardarProducto.addEventListener('click', () => {
  const codigo = codigoInput.value.trim();
  const nombre = nombreInput.value.trim();
  const precio = precioInput.value.trim();
  const cantidad = cantidadInput.value.trim();

  if (!codigo || !nombre || !precio || !cantidad) {
    alert('Por favor completa todos los campos');
    return;
  }

  const producto = { codigo, nombre, precio, cantidad };

  if (editIndex === -1) {
    productos.push(producto);
  } else {
    productos[editIndex] = producto;
    editIndex = -1;
  }

  limpiarFormulario();
  renderTabla();
});

function renderTabla() {
  productosTabla.innerHTML = '';

  productos.forEach((producto, index) => {
    const fila = document.createElement('tr');

    fila.innerHTML = `
      <td>${producto.codigo}</td>
      <td>${producto.nombre}</td>
      <td>${producto.precio}</td>
      <td>${producto.cantidad}</td>
      <td>
        <button class="editar" onclick="editarProducto(${index})">Editar</button>
        <button class="eliminar" onclick="eliminarProducto(${index})">Eliminar</button>
      </td>
    `;
    productosTabla.appendChild(fila);
  });
}

function editarProducto(index) {
  const producto = productos[index];
  codigoInput.value = producto.codigo;
  nombreInput.value = producto.nombre;
  precioInput.value = producto.precio;
  cantidadInput.value = producto.cantidad;
  editIndex = index;
}

function eliminarProducto(index) {
  productos.splice(index, 1);
  renderTabla();
}

function limpiarFormulario() {
  codigoInput.value = '';
  nombreInput.value = '';
  precioInput.value = '';
  cantidadInput.value = '';
}
