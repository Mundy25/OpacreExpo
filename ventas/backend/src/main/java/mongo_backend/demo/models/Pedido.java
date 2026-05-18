//package mongo_backend.demo.models;
//
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//
//import java.time.LocalDate;
//import java.util.List;
//import mongo_backend.demo.models.DireccionEnvio;
//
//@Document(collection = "pedidos")
//public class Pedido {
//
//    @Id
//    private String id;
//
//    private String pedidoId;
//    private String numeroPedido;
//    private String clienteId;
//    private String usuarioId;
//    private String canal;
//    private LocalDate fechaPedido;
//    private DireccionEnvio direccionEnvio;
//    private List<DetallePedido> detalles;
//    private String estadoProduccion;
//    private Factura factura;
//
//    public String getId() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    public String getPedidoId() {
//        return pedidoId;
//    }
//
//    public void setPedidoId(String pedidoId) {
//        this.pedidoId = pedidoId;
//    }
//
//    public String getNumeroPedido() {
//        return numeroPedido;
//    }
//
//    public void setNumeroPedido(String numeroPedido) {
//        this.numeroPedido = numeroPedido;
//    }
//
//    public String getClienteId() {
//        return clienteId;
//    }
//
//    public void setClienteId(String clienteId) {
//        this.clienteId = clienteId;
//    }
//
//    public String getUsuarioId() {
//        return usuarioId;
//    }
//
//    public void setUsuarioId(String usuarioId) {
//        this.usuarioId = usuarioId;
//    }
//
//    public String getCanal() {
//        return canal;
//    }
//
//    public void setCanal(String canal) {
//        this.canal = canal;
//    }
//
//    public LocalDate getFechaPedido() {
//        return fechaPedido;
//    }
//
//    public void setFechaPedido(LocalDate fechaPedido) {
//        this.fechaPedido = fechaPedido;
//    }
//
//    public DireccionEnvio getDireccionEnvio() {
//        return direccionEnvio;
//    }
//
//    public void setDireccionEnvio(DireccionEnvio direccionEnvio) {
//        this.direccionEnvio = direccionEnvio;
//    }
//
//    public List<DetallePedido> getDetalles() {
//        return detalles;
//    }
//
//    public void setDetalles(List<DetallePedido> detalles) {
//        this.detalles = detalles;
//    }
//
//    public String getEstadoProduccion() {
//        return estadoProduccion;
//    }
//
//    public void setEstadoProduccion(String estadoProduccion) {
//        this.estadoProduccion = estadoProduccion;
//    }
//
//    public Factura getFactura() {
//        return factura;
//    }
//
//    public void setFactura(Factura factura) {
//        this.factura = factura;
//    }
//}


package mongo_backend.demo.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;
import mongo_backend.demo.models.DireccionEnvio;

@Document(collection = "pedidos")
public class Pedido {

    @Id
    private String id;

    private String pedidoId;
    private String numeroPedido;
    private String clienteId;
    private String usuarioId;
    private String canal;
    private LocalDate fechaPedido;
    private DireccionEnvio direccionEnvio;
    private List<DetallePedido> detalles;
    private String estadoProduccion;
    private Factura factura;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(String pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(String numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public String getClienteId() {
        return clienteId;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public LocalDate getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(LocalDate fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public DireccionEnvio getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(DireccionEnvio direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    public String getEstadoProduccion() {
        return estadoProduccion;
    }

    public void setEstadoProduccion(String estadoProduccion) {
        this.estadoProduccion = estadoProduccion;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }
}