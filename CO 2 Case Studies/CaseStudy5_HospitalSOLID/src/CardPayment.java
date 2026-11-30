package case5;

import java.util.UUID;

public final class CardPayment implements PaymentStrategy {
    public String pay(long amountPaise) {
        CashPayment.validate(amountPaise);
        return "CARD-" + UUID.randomUUID();
    }
    public String getMethodName() { return "Card"; }
}
