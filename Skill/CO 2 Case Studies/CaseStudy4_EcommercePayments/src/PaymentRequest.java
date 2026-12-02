package case4;

/** Immutable request shared by all payment channels. */
public final class PaymentRequest {
    private final String reference;
    private final long amountPaise;
    private final String currency;

    public PaymentRequest(String reference, long amountPaise, String currency) {
        this.reference = reference;
        this.amountPaise = amountPaise;
        this.currency = currency;
    }

    public String getReference() { return reference; }
    public long getAmountPaise() { return amountPaise; }
    public String getCurrency() { return currency; }
}
