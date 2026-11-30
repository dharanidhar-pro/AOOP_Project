package case5;

import java.util.UUID;

public final class CashPayment implements PaymentStrategy {
    public String pay(long amountPaise) {
        validate(amountPaise);
        return "CASH-" + UUID.randomUUID();
    }
    public String getMethodName() { return "Cash"; }

    static void validate(long amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
    }
}
