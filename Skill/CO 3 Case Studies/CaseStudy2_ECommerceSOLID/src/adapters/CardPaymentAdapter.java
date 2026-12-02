package case2.adapters;
import case2.ports.*;
public final class CardPaymentAdapter implements PaymentProcessor {
    public PaymentReceipt pay(String orderId, double amount) {
        System.out.println("Card provider: charged Rs." + amount + " for " + orderId);
        return new PaymentReceipt("CARD-" + orderId, true);
    }
}