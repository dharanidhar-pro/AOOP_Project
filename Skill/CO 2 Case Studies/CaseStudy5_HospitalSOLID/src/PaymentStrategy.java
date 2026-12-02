package case5;

/** Strategy role: each payment method implements the same settlement contract. */
public interface PaymentStrategy {
    String pay(long amountPaise);
    String getMethodName();
}
