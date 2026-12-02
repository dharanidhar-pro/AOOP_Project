package case2.adapters;
import case2.ports.*;
public final class UpiPaymentAdapter implements PaymentProcessor {
    public PaymentReceipt pay(String orderId, double amount) {
        System.out.println("UPI provider: charged Rs." + amount + " for " + orderId);
        return new PaymentReceipt("UPI-" + orderId, true);
    }
}