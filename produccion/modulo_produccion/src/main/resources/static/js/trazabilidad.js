const API = "/api/trazabilidad";

// cargar todo al inicio
window.onload = () => {
  cargarTodo();
};

async function cargarTodo(){
  try {
    const res = await fetch(API);
    const data = await res.json();
    render(data);
  } catch(e){
    console.error("Error:", e);
    document.getElementById("contenedor").innerHTML = "<p>Error cargando datos</p>";
  }
}

async function buscarPorOrden(){
  const id = document.getElementById("ordenId").value;

  if(!id){
    alert("Ingresa ID de orden");
    return;
  }

  try {
    const res = await fetch(`${API}/orden/${id}`);
    const data = await res.json();
    render(data);
  } catch(e){
    console.error("Error:", e);
  }
}

function render(data){
  const cont = document.getElementById("contenedor");

  if(!data || data.length === 0){
    cont.innerHTML = "<p>No hay datos</p>";
    return;
  }

  cont.innerHTML = data.map(t => `
    <div class="card">

      <div><b>Orden:</b> ${t.orden?.$id || 'N/A'}</div>
      <div><b>Producto:</b> ${t.producto?.$id || 'N/A'}</div>
      <div><b>Insumo:</b> ${t.insumo?.$id || 'N/A'}</div>

      <div><b>Lote:</b> ${t.lote || ''}</div>
      <div><b>Cantidad:</b> ${t.cantidadUsada || 0}</div>

      <div class="fecha"><b>Fecha:</b> ${t.fecha || ''}</div>

    </div>
  `).join("");
}