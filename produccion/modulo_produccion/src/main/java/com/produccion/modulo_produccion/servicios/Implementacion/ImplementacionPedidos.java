//package com.produccion.modulo_produccion.servicios.Implementacion;
//
//import com.produccion.modulo_produccion.entidades.Pedidos;
//import com.produccion.modulo_produccion.repositorios.RepositorioPedidos;
//import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosPedidos;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class ImplementacionPedidos implements ServiciosPedidos {
//
//    @Autowired
//    private RepositorioPedidos repositorio;
//
//    @Override
//    public List<Pedidos> listar() {
//        return repositorio.findAll();
//    }
//
//    @Override
//    public List<Pedidos> listarPorEstado(String estado) {
//        return repositorio.findByEstado(estado);
//    }
//
//    @Override
//    public Pedidos obtenerPorId(String id) {
//        return repositorio.findById(id)
//                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));
//    }
//
//    @Override
//    public Pedidos crear(Pedidos pedido) {
//        // Calcular total automáticamente en el backend
//        if (pedido.getCantidad() != null && pedido.getPrecio() != null) {
//            pedido.setTotal(pedido.getCantidad() * pedido.getPrecio());
//        }
//        if (pedido.getEstado() == null || pedido.getEstado().isEmpty()) {
//            pedido.setEstado("pendiente");
//        }
//        return repositorio.save(pedido);
//    }
//
//    @Override
//    public Pedidos actualizar(String id, Pedidos pedido) {
//        Pedidos existente = obtenerPorId(id);
//        existente.setCliente(pedido.getCliente());
//        existente.setTelefono(pedido.getTelefono());
//        existente.setFecha(pedido.getFecha());
//        existente.setProducto(pedido.getProducto());
//        existente.setCantidad(pedido.getCantidad());
//        existente.setPrecio(pedido.getPrecio());
//        existente.setEstado(pedido.getEstado());
//        existente.setNotas(pedido.getNotas());
//        // Recalcular total
//        if (pedido.getCantidad() != null && pedido.getPrecio() != null) {
//            existente.setTotal(pedido.getCantidad() * pedido.getPrecio());
//        }
//        return repositorio.save(existente);
//    }
//
//    @Override
//    public void eliminar(String id) {
//        repositorio.deleteById(id);
//    }
//}

package com.produccion.modulo_produccion.servicios.Implementacion;

import com.produccion.modulo_produccion.entidades.Pedidos;
import com.produccion.modulo_produccion.repositorios.RepositorioPedidos;
import com.produccion.modulo_produccion.servicios.Interfaz.ServiciosPedidos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplementacionPedidos implements ServiciosPedidos {

    @Autowired
    private RepositorioPedidos repositorio;

    @Override
    public List<Pedidos> listar() {
        return repositorio.findAll();
    }

    @Override
    public List<Pedidos> listarPorEstado(String estado) {
        return repositorio.findByEstadoProduccion(estado);
    }

    @Override
    public Pedidos obtenerPorId(String id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));
    }

    @Override
    public Pedidos crear(Pedidos pedido) {
        if (pedido.getEstadoProduccion() == null || pedido.getEstadoProduccion().isEmpty()) {
            pedido.setEstadoProduccion("pendiente");
        }
        return repositorio.save(pedido);
    }

    @Override
    public Pedidos actualizar(String id, Pedidos pedido) {
        Pedidos existente = obtenerPorId(id);
        existente.setClienteId(pedido.getClienteId());
        existente.setUsuarioId(pedido.getUsuarioId());
        existente.setCanal(pedido.getCanal());
        existente.setFechaPedido(pedido.getFechaPedido());
        existente.setDireccionEnvio(pedido.getDireccionEnvio());
        existente.setDetalles(pedido.getDetalles());
        existente.setEstadoProduccion(pedido.getEstadoProduccion());
        existente.setFactura(pedido.getFactura());
        return repositorio.save(existente);
    }

    @Override
    public void eliminar(String id) {
        repositorio.deleteById(id);
    }
}