package app.models;

/**
 * Item de pedido: producto + cantidad.
 */
public class PedidoItem {
    private Producto producto;
    private int cantidad;

    public PedidoItem(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }

    public double subtotal() {
        return producto.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return String.format("%d x %s = $%.2f", cantidad, producto.getNombre(), subtotal());
    }
}
