package app.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Pedido: agrupa items, referencia a cliente, y estado.
 * Usa Streams para cálculo de totales y filtros si fuera necesario.
 */
public class Pedido {
    private String id;
    private Cliente cliente;
    private List<PedidoItem> items;
    private boolean pagado;

    public Pedido(String id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.items = new ArrayList<>();
        this.pagado = false;
    }

    public void agregarItem(PedidoItem item) {
        items.add(item);
    }

    public double total() {
        // Programación funcional: sum con stream
        return items.stream()
                .mapToDouble(PedidoItem::subtotal)
                .sum();
    }

    public int totalProductos() {
        return items.stream().mapToInt(PedidoItem::getCantidad).sum();
    }

    public void marcarPagado() { this.pagado = true; }
    public boolean isPagado() { return pagado; }

    public String getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public List<PedidoItem> getItems() { return items; }

    @Override
    public String toString() {
        return String.format("Pedido %s | Cliente: %s | Total: $%.2f | Items: %d | Pagado: %s",
                id, cliente.getNombre(), total(), totalProductos(), pagado ? "Sí" : "No");
    }
}
