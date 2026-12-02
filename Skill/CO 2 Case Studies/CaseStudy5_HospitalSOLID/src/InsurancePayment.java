package case5;

import java.util.UUID;

public final class InsurancePayment implements PaymentStrategy {
    public String pay(long amountPaise) {
        CashPayment.validate(amountPaise);
        return "INS-" + UUID.randomUUID();
    }
    public String getMethodName() { return "Insurance"; }
}
