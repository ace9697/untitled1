package app.system;

import app.models.*;
import app.factory.ProductFactory;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Sistema: SINGLETON que gestiona productos y pedidos.
 */
public class Sistema {

    // Instancia única
    private static Sistema instancia;

    private Map<String, Producto> productos;
    private Map<String, Pedido> pedidos;

    private Sistema() {
        productos = new HashMap<>();
        pedidos = new HashMap<>();
        inicializarMockData();
    }

    // Método estático para obtener la instancia (Singleton)
    public static synchronized Sistema getInstance() {
        if (instancia == null) {
            instancia = new Sistema();
        }
        return instancia;
    }

    private void inicializarMockData() {
        // Agregar algunos productos usando el Factory
        Producto p1 = ProductFactory.create("P1", "Hamburguesa Clásica", "Comida", 12.50);
        Producto p2 = ProductFactory.create("P2", "Papas Fritas", "Acompañamiento", 4.00);
        Producto p3 = ProductFactory.create("P3", "Refresco", "Bebida", 2.50);

        productos.put(p1.getId(), p1);
        productos.put(p2.getId(), p2);
        productos.put(p3.getId(), p3);
    }

    // CRUD productos (ejemplo)
    public void addProducto(Producto p) {
        productos.put(p.getId(), p);
    }

    public Optional<Producto> getProducto(String id) {
        return Optional.ofNullable(productos.get(id));
    }

    public List<Producto> buscarPorTipo(String tipo) {
        // Uso de streams: filtrar por tipo (ignorar mayúsculas)
        return productos.values().stream()
                .filter(p -> p.getTipo().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());
    }

    public Pedido crearPedido(String pedidoId, Cliente cliente) {
        Pedido pedido = new Pedido(pedidoId, cliente);
        pedidos.put(pedidoId, pedido);
        return pedido;
    }

    public void registrarPedido(Pedido pedido) {
        pedidos.put(pedido.getId(), pedido);
    }

    public List<Pedido> obtenerPedidosNoPagados() {
        return pedidos.values().stream().filter(p -> !p.isPagado()).collect(Collectors.toList());
    }

    public Map<String, Pedido> getAllPedidos() {
        return Collections.unmodifiableMap(pedidos);
    }
}
