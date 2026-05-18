// Configuración de la API
const API_BASE = "http://localhost:8081";
// ✅ CORRECCIÓN: Ruta correcta según el @RequestMapping del controlador
const API_CONTEXT = "/api/ordenes_de_produccion";

// Referencias a elementos del DOM
const productoSelect = document.getElementById("producto");
const cantidadInput = document.getElementById("cantidad");
const tabla = document.getElementById("tablaOrdenes");
const refrescarBtn = document.getElementById("refrescarBtn");

/**
 * Muestra una notificación temporal en el banner flotante superior.
 */
function mostrarNotificacion(texto, tipo = "info") {
  const banner = document.getElementById("notificacion");
  if (banner) {
    banner.className = `alert alert-${tipo}`;
    banner.innerHTML = texto;
    banner.style.display = "block";
    setTimeout(() => banner.style.display = "none", 4000);
  } else {
    alert(texto);
  }
}

/**
 * Carga la lista de productos disponibles en el <select>.
 */
async function cargarProductos() {
  try {
    const urlProductos = API_BASE + API_CONTEXT + "/productos";
    console.log("📡 Cargando productos desde:", urlProductos);
    productoSelect.innerHTML = "<option>Cargando productos...</option>";

    const res = await fetch(urlProductos);

    if (!res.ok) {
      throw new Error(`Error ${res.status}: Fallo al cargar productos`);
    }

    const productos = await res.json();
    console.log("✅ Productos recibidos:", productos);

    productoSelect.innerHTML = "";

    if (!Array.isArray(productos) || productos.length === 0) {
      productoSelect.innerHTML = "<option disabled>No hay productos disponibles</option>";
      return;
    }

    productos.forEach(p => {
      const option = document.createElement("option");
      option.value = p.id || p._id;
      option.textContent = `${p.codigo} - ${p.nombre}`;
      productoSelect.appendChild(option);
    });

  } catch (error) {
    console.error("❌ Error al cargar productos:", error);
    productoSelect.innerHTML = `<option disabled>Error: ${error.message}</option>`;
    mostrarNotificacion("❌ Error al cargar productos. Revisa la consola.", "danger");
  }
}

/**
 * Carga y renderiza la lista de órdenes de producción.
 */
async function cargarOrdenes() {
  try {
    const urlOrdenes = API_BASE + API_CONTEXT;
    console.log("📡 Cargando órdenes desde:", urlOrdenes);
    tabla.innerHTML = "<tr><td colspan='5'>Cargando órdenes...</td></tr>";

    const res = await fetch(urlOrdenes);

    if (!res.ok) {
      throw new Error(`Error ${res.status}: Fallo al cargar órdenes`);
    }

    const ordenes = await res.json();
    console.log("✅ Órdenes recibidas:", ordenes);

    tabla.innerHTML = "";

    if (!Array.isArray(ordenes) || ordenes.length === 0) {
      tabla.innerHTML = "<tr><td colspan='5' style='text-align: center;'>No hay órdenes registradas</td></tr>";
      return;
    }

    ordenes.forEach(o => {
      const row = document.createElement("tr");
      const accionHtml = o.estado === "PENDIENTE"
        ? `<button class="btn btn-sm btn-success" onclick="procesarOrden('${o.id}')">Procesar</button>`
        : `<span class="badge bg-secondary">Procesada</span>`;

      row.innerHTML = `
        <td>${o.codigo || 'N/A'}</td>
        <td>${o.productos?.nombre || "N/A"}</td>
        <td>${o.cantidad || 0}</td>
        <td><span class="badge ${o.estado === 'PENDIENTE' ? 'bg-warning' : 'bg-success'}">${o.estado}</span></td>
        <td>${accionHtml}</td>
      `;
      tabla.appendChild(row);
    });

  } catch (error) {
    console.error("❌ Error al cargar órdenes:", error);
    tabla.innerHTML = "<tr><td colspan='5' style='text-align: center; color: red;'>Error al cargar órdenes</td></tr>";
    mostrarNotificacion("❌ Error al cargar órdenes", "danger");
  }
}

/**
 * Crea una nueva orden de producción.
 */
async function crearOrden(e) {
  e.preventDefault();

  const idProducto = productoSelect.value;
  const cantidad = parseInt(cantidadInput.value, 10);

  if (!idProducto || isNaN(cantidad) || cantidad <= 0) {
    mostrarNotificacion("Por favor, selecciona un producto y una cantidad válida.", "warning");
    return;
  }

  try {
    console.log("📡 Creando orden:", { idProducto, cantidad });

    // ✅ CORRECCIÓN: Usando query params como espera el controlador
    const url = `${API_BASE}${API_CONTEXT}?idProducto=${encodeURIComponent(idProducto)}&cantidad=${cantidad}`;
    
    const res = await fetch(url, {
      method: "POST",
      headers: { 
        "Content-Type": "application/json"
      }
    });

    if (res.ok) {
      const orden = await res.json();
      console.log("✅ Orden creada:", orden);
      mostrarNotificacion(`✅ Orden creada: ${orden.codigo}`, "success");
      cantidadInput.value = "";
      cargarOrdenes();
    } else {
      const errorText = await res.text();
      console.error("❌ Error del servidor:", errorText);
      mostrarNotificacion(`❌ Error al crear la orden: ${errorText}`, "danger");
    }

  } catch (error) {
    console.error("❌ Error de conexión al crear orden:", error);
    mostrarNotificacion("❌ Error de conexión con el servidor", "danger");
  }
}

/**
 * Procesa una orden, cambiando su estado de PENDIENTE a PROCESADA.
 */
async function procesarOrden(id) {
  try {
    const urlProcesar = `${API_BASE}${API_CONTEXT}/procesar/${id}`;
    console.log("📡 Procesando orden:", urlProcesar);

    const res = await fetch(urlProcesar, {
      method: "PUT"
    });

    if (res.ok) {
      const orden = await res.json();
      console.log("✅ Orden procesada:", orden);
      mostrarNotificacion(`✅ Orden ${orden.codigo} procesada correctamente`, "success");
    } else {
      const errorTexto = await res.text();
      console.error("❌ Error del servidor al procesar:", errorTexto);

      let mensajeLimpio = "⚠️ No se pudo procesar la orden.";
      const match = errorTexto.match(/Stock insuficiente de: ([A-Za-zÁÉÍÓÚáéíóúñÑ0-9 _-]+)/);
      if (match && match[1]) {
        mensajeLimpio = `⚠️ Stock insuficiente de: ${match[1]}`;
      } else if (res.status === 404) {
        mensajeLimpio = "❌ Orden no encontrada o ya procesada.";
      } else {
        mensajeLimpio = `❌ Error: ${errorTexto}`;
      }

      mostrarNotificacion(mensajeLimpio, "warning");
    }

    cargarOrdenes();

  } catch (error) {
    console.error("❌ Error de conexión al procesar orden:", error);
    mostrarNotificacion("❌ Error de conexión con el servidor", "danger");
  }
}

// Event Listeners
document.getElementById("formOrden").addEventListener("submit", crearOrden);
refrescarBtn.addEventListener("click", cargarOrdenes);

// Inicializar al cargar la página
window.addEventListener('DOMContentLoaded', () => {
  console.log("🚀 Aplicación iniciada");
  console.log("📡 API Base:", API_BASE);
  console.log("📡 API Context:", API_CONTEXT);
  cargarProductos();
  cargarOrdenes();
});