const API = "http://localhost:8081/api/clientes";

async function cargarClientes() {
  try {
    const res      = await fetch(API);
    const clientes = await res.json();
    const tbody    = document.getElementById("clientesTabla");
    tbody.innerHTML = "";

    if (clientes.length === 0) {
      tbody.innerHTML = `<tr><td colspan="5" style="text-align:center">No hay clientes registrados</td></tr>`;
      return;
    }

    clientes.forEach(c => {
      const fila = document.createElement("tr");
      fila.innerHTML = `
        <td>${c.nombre}</td>
        <td>${c.email}</td>
        <td>${c.edad}</td>
        <td>${c.ciudad}</td>
        <td>
          <button class="editar"   onclick="editarCliente('${c.id}')">Editar</button>
          <button class="eliminar" onclick="eliminarCliente('${c.id}')">Eliminar</button>
        </td>
      `;
      tbody.appendChild(fila);
    });
  } catch (err) {
    console.error("Error al cargar clientes:", err);
  }
}

document.getElementById("guardarBtn").addEventListener("click", async () => {
  const nombre = document.getElementById("nombre").value.trim();
  const email  = document.getElementById("email").value.trim();
  const edad   = document.getElementById("edad").value.trim();
  const ciudad = document.getElementById("ciudad").value.trim();
  const editId = document.getElementById("editId").value;

  if (!nombre || !email || !edad || !ciudad) {
    alert("Por favor completa todos los campos");
    return;
  }

  const cliente = { nombre, email, edad, ciudad };

  try {
    if (editId) {
      await fetch(`${API}/${editId}`, {
        method:  "PUT",
        headers: { "Content-Type": "application/json" },
        body:    JSON.stringify(cliente)
      });
    } else {
      await fetch(API, {
        method:  "POST",
        headers: { "Content-Type": "application/json" },
        body:    JSON.stringify(cliente)
      });
    }
    limpiarFormulario();
    cargarClientes();
  } catch (err) {
    console.error("Error al guardar cliente:", err);
  }
});

async function editarCliente(id) {
  const res     = await fetch(`${API}/${id}`);
  const cliente = await res.json();

  document.getElementById("editId").value = cliente.id;
  document.getElementById("nombre").value = cliente.nombre;
  document.getElementById("email").value  = cliente.email;
  document.getElementById("edad").value   = cliente.edad;
  document.getElementById("ciudad").value = cliente.ciudad;
  document.getElementById("cancelarBtn").style.display = "inline-block";
}

async function eliminarCliente(id) {
  if (!confirm("¿Eliminar este cliente?")) return;
  await fetch(`${API}/${id}`, { method: "DELETE" });
  cargarClientes();
}

document.getElementById("cancelarBtn").addEventListener("click", limpiarFormulario);

function limpiarFormulario() {
  ["editId", "nombre", "email", "edad", "ciudad"].forEach(id => {
    document.getElementById(id).value = "";
  });
  document.getElementById("cancelarBtn").style.display = "none";
}

cargarClientes();