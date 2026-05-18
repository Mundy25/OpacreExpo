package mongo_backend.demo.servicios;

import mongo_backend.demo.models.DetallePedido;
import mongo_backend.demo.models.Pedido;
import mongo_backend.demo.repositorios.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Value("${produccion.url}")
    private String produccionUrl;

    @Value("${ventas.web.max-por-pedido:15}")
    private int maxPorPedidoWeb;

    /**
     * Crea un pedido desde el canal WEB.
     * Flujo:
     * 1. Valida que ningún producto supere el tope de 15 unidades
     * 2. Consulta stock disponible para web en producción
     * 3. Descuenta stock en producción por cada producto
     * 4. Guarda el pedido en db_ventas
     * 5. Registra copia del pedido en producción
     */
    public Pedido crearPedidoWeb(Pedido pedido) {
        pedido.setCanal("WEB");
        pedido.setFechaPedido(LocalDate.now());

        RestTemplate restTemplate = new RestTemplate();

        // 1. Validar tope de 15 unidades por producto
        for (DetallePedido detalle : pedido.getDetalles()) {
            if (detalle.getCantidad() > maxPorPedidoWeb) {
                throw new RuntimeException(
                    "El producto '" + detalle.getNombre() + "' supera el máximo permitido " +
                    "por pedido web (" + maxPorPedidoWeb + " unidades). " +
                    "Para pedidos mayores contáctenos directamente."
                );
            }
        }

        // 2 y 3. Consultar y descontar stock en producción por cada producto
        for (DetallePedido detalle : pedido.getDetalles()) {
            String urlProducto = produccionUrl + "/api/productos/codigo/" + detalle.getProductoId();

            try {
                // Consultar stock disponible para web
                @SuppressWarnings("rawtypes")
                Map productoMap = restTemplate.getForObject(urlProducto, Map.class);

                if (productoMap == null) {
                    throw new RuntimeException("Producto no encontrado: " + detalle.getProductoId());
                }

                Number stockDisponibleWeb = (Number) productoMap.get("stockDisponibleWeb");
                if (stockDisponibleWeb == null || stockDisponibleWeb.longValue() < detalle.getCantidad()) {
                    String nombre = (String) productoMap.getOrDefault("nombre", detalle.getProductoId());
                    long disponible = stockDisponibleWeb != null ? stockDisponibleWeb.longValue() : 0;
                    throw new RuntimeException(
                        "Stock insuficiente para '" + nombre + "'. " +
                        "Disponible: " + disponible + " unidades."
                    );
                }

                // Descontar stock en producción
                String idProducto = (String) productoMap.get("id");
                String urlDescontar = produccionUrl + "/api/productos/" + idProducto + "/descontar";

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                HttpEntity<Map<String, Long>> request = new HttpEntity<>(
                    Map.of("cantidad", (long) detalle.getCantidad()), headers
                );

                ResponseEntity<Map> respuesta = restTemplate.exchange(
                    urlDescontar,
                    org.springframework.http.HttpMethod.PUT,
                    request,
                    Map.class
                );

                if (!respuesta.getStatusCode().is2xxSuccessful()) {
                    throw new RuntimeException("Error al descontar stock de: " + detalle.getProductoId());
                }

            } catch (RuntimeException e) {
                throw e; // relanzar errores de validación
            } catch (Exception e) {
                throw new RuntimeException(
                    "Error al verificar stock en producción para '" + detalle.getProductoId() + "': " + e.getMessage()
                );
            }
        }

        // 4. Guardar pedido en db_ventas
        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        // 5. Registrar copia en producción (para visibilidad del operario)
        notificarProduccion(pedidoGuardado, restTemplate);

        return pedidoGuardado;
    }

    private void notificarProduccion(Pedido pedido, RestTemplate restTemplate) {
        try {
            String url = produccionUrl + "/api/pedidos";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Pedido> request = new HttpEntity<>(pedido, headers);
            restTemplate.postForObject(url, request, Object.class);
        } catch (Exception e) {
            // No bloquea la venta — el pedido ya está guardado en ventas
            System.err.println("No se pudo registrar copia en producción: " + e.getMessage());
        }
    }

    public List<Pedido> obtenerTodos() {
        return pedidoRepository.findAll();
    }
}
