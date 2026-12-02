package case4;

/** Deliberately defective processor used to prove that contract tests catch bugs. */
public final class SaboteurPaymentProcessor implements PaymentProcessor {
    public PaymentResult process(PaymentRequest request) {
        long amount = request == null ? 0 : request.getAmountPaise();
        String currency = request == null ? "INR" : request.getCurrency();
        // Defect: accepts zero/negative amounts and reports success without a transaction ID.
        return new PaymentResult(PaymentStatus.SUCCESS, null, amount, currency,
                "Saboteur incorrectly reported success");
    }

    public String getProcessorName() { return "Saboteur"; }
}
