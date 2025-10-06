package app.payment;

import app.models.Pedido;

/**
 * Pago con tarjeta (simulado). Aquí podrías incluir validaciones de número, expiración, etc.
 */
public class CardPayment implements PaymenStrategy {

    private String cardNumber;
    private String holder;

    public CardPayment(String cardNumber, String holder) {
        this.cardNumber = cardNumber;
        this.holder = holder;
    }

    @Override
    public boolean pay(Pedido pedido, double amount) {
        try {
            // Validaciones simples
            if (cardNumber == null || cardNumber.length() < 12) {
                throw new IllegalArgumentException("Número de tarjeta inválido");
            }
            // Simular autorización
            System.out.println("Autorizando tarjeta...");
            // INTERPRETACIÓN: si la autorización falla, el pedido no será marcado como pagado.
            pedido.marcarPagado();
            System.out.println("Pago con tarjeta aceptado para " + holder);
            return true;
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERROR] Pago con tarjeta falló: " + ex.getMessage());
            return false;
        }
    }
}
