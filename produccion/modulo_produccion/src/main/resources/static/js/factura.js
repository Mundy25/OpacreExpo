
let clientes = [
  { id: 1, nombre: "Juan Pérez" },
  { id: 2, nombre: "María García" },
  { id: 3, nombre: "Carlos López" }
];

let facturas = [];

const clienteSelect = document.getElementById("clienteFactura");
const codigoInput = document.getElementById("codigoFactura");
const fechaInput = document.getElementById("fechaFactura");
const totalInput = document.getElementById("totalFactura");
const crearBtn = document.getElementById("crearFactura");
const tabla = document.getElementById("tablaFacturas");
const refrescarBtn = document.getElementById("refrescarBtn");


function cargarClientes() {
  clientes.forEach(c => {
    const option = document.createElement("option");
    option.value = c.nombre;
    option.textContent = c.nombre;
    clienteSelect.appendChild(option);
  });
}


function cargarFacturas() {
  tabla.innerHTML = "";

  if (facturas.length === 0) {
    tabla.innerHTML = `<tr><td colspan="5">No hay facturas registradas.</td></tr>`;
    return;
  }

  facturas.forEach(f => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${f.codigo}</td>
      <td>${f.cliente}</td>
      <td>${f.fecha}</td>
      <td>$${f.total.toLocaleString("es-CO")}</td>
      <td><button class="refresh" onclick="eliminarFactura('${f.codigo}')">Eliminar</button></td>
    `;
    tabla.appendChild(row);
  });
}

function crearFactura() {
  const codigo = codigoInput.value.trim();
  const cliente = clienteSelect.value;
  const fecha = fechaInput.value;
  const total = parseFloat(totalInput.value);

  if (!codigo || !cliente || !fecha || !total || total <= 0) {
    alert("Por favor complete todos los campos correctamente.");
    return;
  }

  const factura = { codigo, cliente, fecha, total };
  facturas.push(factura);

  cargarFacturas();
  limpiarCampos();
}


function eliminarFactura(codigo) {
  facturas = facturas.filter(f => f.codigo !== codigo);
  cargarFacturas();
}


function limpiarCampos() {
  codigoInput.value = "";
  clienteSelect.value = "";
  fechaInput.value = "";
  totalInput.value = "";
}


crearBtn.addEventListener("click", crearFactura);
refrescarBtn.addEventListener("click", cargarFacturas);


window.onload = () => {
  cargarClientes();
  cargarFacturas();
};
