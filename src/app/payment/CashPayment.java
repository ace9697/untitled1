package app.payment;

import app.models.Pedido;

/**
 * Pago en efectivo (ejemplo simple).
 */
public class CashPayment implements PaymenStrategy {

    @Override
    public boolean pay(Pedido pedido, double amount) {
        // Validación: el amount debe ser >= total
        if (amount < pedido.total()) {
            System.out.println("[ERROR] Monto en efectivo insuficiente.");
            return false;
        }
        pedido.marcarPagado();
        System.out.println(String.format("Pago en efectivo aceptado. Cambio: $%.2f", amount - pedido.total()));
        return true;
    }
}
