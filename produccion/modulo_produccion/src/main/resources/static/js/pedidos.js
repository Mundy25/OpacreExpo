// ============================================================
//  pedido.js — Lógica de Gestión de Pedidos
//  Vincula con: pedidos.html
//  Almacenamiento: localStorage
// ============================================================

/* ── Estado global ── */
let pedidos      = JSON.parse(localStorage.getItem('pedidos') || '[]');
let filtroActivo = 'todos';
let nextId       = parseInt(localStorage.getItem('nextId') || '1');
let toastTimer   = null;

/* ── Inicialización ── */
document.addEventListener('DOMContentLoaded', () => {
  // Fecha de hoy por defecto
  document.getElementById('fecha').valueAsDate = new Date();

  // Evento del buscador
  document.getElementById('buscar').addEventListener('input', renderTabla);

  // Evento guardar
  document.getElementById('guardarBtn').addEventListener('click', guardarPedido);

  // Evento cancelar edición
  document.getElementById('cancelarBtn').addEventListener('click', cancelarEdicion);

  // Render inicial
  renderTabla();
  actualizarStats();
});

// ============================================================
//  GUARDAR (crear o editar)
// ============================================================
function guardarPedido() {
  const cliente  = document.getElementById('cliente').value.trim();
  const telefono = document.getElementById('telefono').value.trim();
  const fecha    = document.getElementById('fecha').value;
  const producto = document.getElementById('producto').value.trim();
  const cantidad = parseInt(document.getElementById('cantidad').value)   || 1;
  const precio   = parseFloat(document.getElementById('precio').value)   || 0;
  const estado   = document.getElementById('estado').value;
  const notas    = document.getElementById('notas').value.trim();
  const editId   = document.getElementById('editId').value;

  // Validación básica
  if (!cliente || !producto) {
    toast('⚠ Completa Cliente y Producto', '#f0c040');
    return;
  }

  const total = (cantidad * precio).toFixed(2);

  if (editId) {
    // Modo edición
    const idx = pedidos.findIndex(p => p.id == editId);
    if (idx > -1) {
      pedidos[idx] = {
        ...pedidos[idx],
        cliente, telefono, fecha, producto,
        cantidad, precio, total, estado, notas
      };
      toast('✓ Pedido actualizado');
    }
  } else {
    // Modo creación
    pedidos.push({
      id: nextId++,
      cliente, telefono, fecha, producto,
      cantidad, precio, total, estado, notas
    });
    toast('✓ Pedido registrado');
  }

  persistir();
  limpiarForm();
  renderTabla();
  actualizarStats();
}

// ============================================================
//  EDITAR — carga el pedido en el formulario
// ============================================================
function editarPedido(id) {
  const p = pedidos.find(x => x.id == id);
  if (!p) return;

  document.getElementById('editId').value   = p.id;
  document.getElementById('cliente').value  = p.cliente;
  document.getElementById('telefono').value = p.telefono  || '';
  document.getElementById('fecha').value    = p.fecha;
  document.getElementById('producto').value = p.producto;
  document.getElementById('cantidad').value = p.cantidad;
  document.getElementById('precio').value   = p.precio;
  document.getElementById('estado').value   = p.estado;
  document.getElementById('notas').value    = p.notas     || '';

  document.getElementById('formTitle').textContent        = '✎ Editando Pedido #' + p.id;
  document.getElementById('cancelarBtn').style.display   = 'block';

  // Scroll al formulario (útil en móvil)
  document.querySelector('.sidebar').scrollIntoView({ behavior: 'smooth' });
}

// ============================================================
//  ELIMINAR
// ============================================================
function eliminarPedido(id) {
  if (!confirm('¿Eliminar este pedido?')) return;
  pedidos = pedidos.filter(p => p.id != id);
  persistir();
  renderTabla();
  actualizarStats();
  toast('✓ Pedido eliminado', '#f87171');
}

// ============================================================
//  CANCELAR EDICIÓN
// ============================================================
function cancelarEdicion() {
  limpiarForm();
  toast('Edición cancelada');
}

// ============================================================
//  FILTRO POR ESTADO
// ============================================================
function setFiltro(estado, btn) {
  filtroActivo = estado;
  document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
  btn.classList.add('active');
  renderTabla();
}

// ============================================================
//  RENDER TABLA
// ============================================================
function renderTabla() {
  const q    = document.getElementById('buscar').value.toLowerCase();
  const tbody = document.getElementById('pedidosTabla');

  // Filtrar por estado + búsqueda de texto
  const data = pedidos.filter(p => {
    const matchFiltro = filtroActivo === 'todos' || p.estado === filtroActivo;
    const matchSearch = !q
      || p.cliente.toLowerCase().includes(q)
      || p.producto.toLowerCase().includes(q)
      || String(p.id).includes(q);
    return matchFiltro && matchSearch;
  });

  // Estado vacío
  if (data.length === 0) {
    tbody.innerHTML = `
      <tr><td colspan="8">
        <div class="empty-state">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
            <path d="M9 5H7a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V7a2 2 0 0 0-2-2h-2"/>
            <rect x="9" y="3" width="6" height="4" rx="1"/>
          </svg>
          <p>No hay pedidos registrados</p>
        </div>
      </td></tr>`;
    return;
  }

  // Renderizar filas (más recientes primero)
  tbody.innerHTML = [...data].reverse().map(p => `
    <tr>
      <td class="td-id">#${String(p.id).padStart(4, '0')}</td>

      <td class="td-cliente">
        ${esc(p.cliente)}
        <br>
        <span style="font-size:.75rem;color:var(--text-muted);font-weight:400">
          ${esc(p.telefono || '')}
        </span>
      </td>

      <td class="td-producto">${esc(p.producto)}</td>

      <td style="font-family:'Space Mono',monospace;font-size:.82rem">
        ${p.cantidad}
      </td>

      <td class="td-total">
        $${parseFloat(p.total).toLocaleString('es-CO', { minimumFractionDigits: 2 })}
      </td>

      <td style="font-size:.8rem;color:var(--text-muted)">
        ${formatFecha(p.fecha)}
      </td>

      <td>
        <span class="badge badge-${p.estado}">${p.estado}</span>
      </td>

      <td>
        <div class="actions">
          <button class="btn-action edit" onclick="editarPedido(${p.id})" title="Editar">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"/>
              <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"/>
            </svg>
          </button>
          <button class="btn-action del" onclick="eliminarPedido(${p.id})" title="Eliminar">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <polyline points="3 6 5 6 21 6"/>
              <path d="M19 6l-1 14a2 2 0 0 1-2 2H8a2 2 0 0 1-2-2L5 6"/>
              <path d="M10 11v6M14 11v6"/>
              <path d="M9 6V4a1 1 0 0 1 1-1h4a1 1 0 0 1 1 1v2"/>
            </svg>
          </button>
        </div>
      </td>
    </tr>
  `).join('');
}

// ============================================================
//  ESTADÍSTICAS DEL HEADER
// ============================================================
function actualizarStats() {
  document.getElementById('statTotal').textContent =
    pedidos.length;

  document.getElementById('statPendiente').textContent =
    pedidos.filter(p => p.estado === 'pendiente').length;

  document.getElementById('statEntregado').textContent =
    pedidos.filter(p => p.estado === 'entregado').length;
}

// ============================================================
//  UTILIDADES
// ============================================================

/** Guarda pedidos y nextId en localStorage */
function persistir() {
  localStorage.setItem('pedidos', JSON.stringify(pedidos));
  localStorage.setItem('nextId',  nextId);
}

/** Limpia todos los campos del formulario */
function limpiarForm() {
  ['cliente', 'telefono', 'producto', 'cantidad', 'precio', 'notas', 'editId']
    .forEach(id => { document.getElementById(id).value = ''; });

  document.getElementById('fecha').valueAsDate      = new Date();
  document.getElementById('estado').value           = 'pendiente';
  document.getElementById('formTitle').textContent  = '+ Nuevo Pedido';
  document.getElementById('cancelarBtn').style.display = 'none';
}

/** Formatea fecha de YYYY-MM-DD a DD/MM/YYYY */
function formatFecha(f) {
  if (!f) return '—';
  const [y, m, d] = f.split('-');
  return `${d}/${m}/${y}`;
}

/** Escapa caracteres HTML para evitar XSS */
function esc(str) {
  return String(str || '')
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;');
}

/** Muestra una notificación temporal */
function toast(msg, color = 'var(--accent)') {
  const el = document.getElementById('toast');
  el.textContent = msg;
  el.style.borderLeftColor = color;
  el.classList.add('show');
  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => el.classList.remove('show'), 2800);
}