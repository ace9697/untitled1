package app;

import app.models.*;
import app.payment.*;
import app.system.Sistema;

/**
 * Clase principal: demo de uso. Ideal para ejecutar y grabar el video.
 *
 * COMENTARIOS / INTERPRETACIONES EN EL CODIGO:
 * - Después de cada operación se imprime un mensaje que interpreta el resultado.
 * - Ejemplo: cuando se marca pagado un pedido, se interpreta "Pedido pagado => listo para preparar".
 */
public class Main {
    public static void main(String[] args) {
        Sistema sys = Sistema.getInstance();

        // Crear cliente (demostración de la subclase)
        Cliente cliente = new Cliente("C1", "Ana Perez", "ana@example.com", "Calle 123");

        // Crear pedido y agregar items
        Pedido pedido = sys.crearPedido("O-100", cliente);
        sys.getProducto("P1").ifPresent(p -> pedido.agregarItem(new PedidoItem(p, 1)));
        sys.getProducto("P2").ifPresent(p -> pedido.agregarItem(new PedidoItem(p, 2)));

        System.out.println("Resumen del pedido creado:");
        System.out.println(pedido);
        // INTERPRETACIÓN: Si total > 20 podría sugerirse promoción; aquí lo imprimimos:
        double total = pedido.total();
        if (total > 20) {
            System.out.println("INTERPRETACIÓN: Pedido con gasto alto — considerar oferta o upsell.");
        } else {
            System.out.println("INTERPRETACIÓN: Pedido en rango estándar.");
        }

        // Pago: probar Strategy (tarjeta y efectivo)
        PaymenStrategy payCard = new CardPayment("123456789012", "Ana Perez");
        boolean success = payCard.pay(pedido, total);
        System.out.println("Estado del pedido tras intento pago con tarjeta: pagado=" + pedido.isPagado());
        // Si no se pagó, probar efectivo con monto insuficiente -> manejo de error
        if (!success) {
            PaymenStrategy payCash = new CashPayment();
            boolean ok = payCash.pay(pedido, total + 0.5);
            System.out.println("Pago en efectivo resultó: " + ok);
        }

        // Mostrar pedidos no pagados (si hay)
        System.out.println("\nPedidos no pagados en el sistema:");
        sys.obtenerPedidosNoPagados().forEach(p -> System.out.println(p.toString()));

        // EJEMPLO adicional: uso de streams en sistema (buscar por tipo)
        System.out.println("\nProductos tipo 'Bebida':");
        sys.buscarPorTipo("Bebida").forEach(System.out::println);

        // Ejemplo de manejo de errores con try-catch (validación de cantidad negativa)
        try {
            PedidoItem invalidItem = new PedidoItem(sys.getProducto("P2").orElseThrow(), -3);
            if (invalidItem.getCantidad() <= 0) throw new IllegalArgumentException("Cantidad debe ser positiva");
            pedido.agregarItem(invalidItem);
        } catch (IllegalArgumentException ex) {
            System.out.println("[VALIDACIÓN] No se pudo agregar item: " + ex.getMessage());
            // INTERPRETACIÓN: El sistema protege la integridad del pedido evitando cantidades inválidas.
        }

        // FIN: resumen final para la entrega
        System.out.println("\n--- Resumen final ---");
        sys.getAllPedidos().values().forEach(System.out::println);
        // INTERPRETACIÓN: Revisar la lista de pedidos para ver su estado (pagado/no pagado) y tomar decisiones operativas.
    }
}
