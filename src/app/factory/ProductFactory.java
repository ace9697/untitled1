package app.factory;

import app.models.Producto;

/**
 * Factory simple para crear productos según tipo.
 * Ejemplo de patrón Factory Method.
 */
public class ProductFactory {

    public static Producto create(String id, String nombre, String tipo, double precio) {
        // Podríamos tener subclases de Producto en función del tipo.
        // Por simplicidad regresamos Producto, pero el factory
        // encapsula la lógica de creación y configuración.
        return new Producto(id, nombre, tipo, precio);
    }
}
