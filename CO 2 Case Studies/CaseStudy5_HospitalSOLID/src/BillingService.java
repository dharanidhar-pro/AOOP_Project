package case5;

/** SRP: billing delegates the actual payment behaviour to an injected strategy. */
public final class BillingService {
    private final PaymentStrategy paymentStrategy;

    public BillingService(PaymentStrategy paymentStrategy) {
        if (paymentStrategy == null) throw new IllegalArgumentException("Payment strategy is required");
        this.paymentStrategy = paymentStrategy;
    }

    public String settleBill(long amountPaise) {
        return paymentStrategy.pay(amountPaise);
    }

    public String getPaymentMethod() { return paymentStrategy.getMethodName(); }
}
