package app.models;

/**
 * Producto simple con nombre, tipo y precio.
 */
public class Producto {
    private String id;
    private String nombre;
    private String tipo;
    private double precio;

    public Producto(String id, String nombre, String tipo, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return String.format("%s (%s) - $%.2f", nombre, tipo, precio);
    }
}
