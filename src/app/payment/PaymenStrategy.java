package app.payment;

import app.models.Pedido;

/**
 * Strategy para método de pago.
 */
public interface PaymenStrategy {
    boolean pay(Pedido pedido, double amount);
}

