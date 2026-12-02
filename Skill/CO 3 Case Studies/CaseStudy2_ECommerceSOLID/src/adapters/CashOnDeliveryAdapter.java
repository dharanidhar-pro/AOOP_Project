package case2.adapters;
import case2.ports.*;
public final class CashOnDeliveryAdapter implements PaymentProcessor {
    public PaymentReceipt pay(String orderId, double amount) {
        System.out.println("COD accepted for " + orderId + " amount Rs." + amount);
        return new PaymentReceipt("COD-" + orderId, true);
    }
}