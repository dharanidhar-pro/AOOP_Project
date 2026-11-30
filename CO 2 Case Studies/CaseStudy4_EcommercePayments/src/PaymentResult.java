package case4;

/** Immutable payment outcome. */
public final class PaymentResult {
    private final PaymentStatus status;
    private final String transactionId;
    private final long amountPaise;
    private final String currency;
    private final String message;

    public PaymentResult(PaymentStatus status, String transactionId,
                         long amountPaise, String currency, String message) {
        this.status = status;
        this.transactionId = transactionId;
        this.amountPaise = amountPaise;
        this.currency = currency;
        this.message = message;
    }

    public PaymentStatus getStatus() { return status; }
    public String getTransactionId() { return transactionId; }
    public long getAmountPaise() { return amountPaise; }
    public String getCurrency() { return currency; }
    public String getMessage() { return message; }
}
