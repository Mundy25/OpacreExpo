const API = "http://localhost:8081/api/proveedores";

async function cargarProveedores() {
  try {
    const res         = await fetch(API);
    const proveedores = await res.json();
    const tbody       = document.getElementById("proveedoresTabla");
    tbody.innerHTML   = "";

    if (proveedores.length === 0) {
      tbody.innerHTML = `<tr><td colspan="5" style="text-align:center">No hay proveedores registrados</td></tr>`;
      return;
    }

    proveedores.forEach(p => {
      const fila = document.createElement("tr");
      fila.innerHTML = `
        <td>${p.nombre}</td>
        <td>${p.empresa}</td>
        <td>${p.telefono}</td>
        <td>${p.ciudad}</td>
        <td>
          <button class="editar"   onclick="editarProveedor('${p.id}')">Editar</button>
          <button class="eliminar" onclick="eliminarProveedor('${p.id}')">Eliminar</button>
        </td>
      `;
      tbody.appendChild(fila);
    });
  } catch (err) {
    console.error("Error al cargar proveedores:", err);
  }
}

document.getElementById("guardarProveedor").addEventListener("click", async () => {
  const nombre   = document.getElementById("nombreProveedor").value.trim();
  const empresa  = document.getElementById("empresaProveedor").value.trim();
  const telefono = document.getElementById("telefonoProveedor").value.trim();
  const ciudad   = document.getElementById("ciudadProveedor").value.trim();
  const editId   = document.getElementById("editId").value;

  if (!nombre || !empresa || !telefono || !ciudad) {
    alert("Por favor completa todos los campos");
    return;
  }

  const proveedor = { nombre, empresa, telefono, ciudad };

  try {
    if (editId) {
      await fetch(`${API}/${editId}`, {
        method:  "PUT",
        headers: { "Content-Type": "application/json" },
        body:    JSON.stringify(proveedor)
      });
    } else {
      await fetch(API, {
        method:  "POST",
        headers: { "Content-Type": "application/json" },
        body:    JSON.stringify(proveedor)
      });
    }
    limpiarFormulario();
    cargarProveedores();
  } catch (err) {
    console.error("Error al guardar proveedor:", err);
  }
});

async function editarProveedor(id) {
  const res       = await fetch(`${API}/${id}`);
  const proveedor = await res.json();

  document.getElementById("editId").value              = proveedor.id;
  document.getElementById("nombreProveedor").value     = proveedor.nombre;
  document.getElementById("empresaProveedor").value    = proveedor.empresa;
  document.getElementById("telefonoProveedor").value   = proveedor.telefono;
  document.getElementById("ciudadProveedor").value     = proveedor.ciudad;
  document.getElementById("cancelarProveedor").style.display = "inline-block";
}

async function eliminarProveedor(id) {
  if (!confirm("¿Eliminar este proveedor?")) return;
  await fetch(`${API}/${id}`, { method: "DELETE" });
  cargarProveedores();
}

document.getElementById("cancelarProveedor").addEventListener("click", limpiarFormulario);

function limpiarFormulario() {
  ["editId", "nombreProveedor", "empresaProveedor", "telefonoProveedor", "ciudadProveedor"]
    .forEach(id => { document.getElementById(id).value = ""; });
  document.getElementById("cancelarProveedor").style.display = "none";
}

cargarProveedores();