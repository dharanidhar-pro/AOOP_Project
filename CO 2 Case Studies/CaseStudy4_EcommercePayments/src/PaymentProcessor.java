package case4;

/**
 * Common contract for credit card, UPI and net banking payments.
 * Preconditions: request is non-null; reference is non-blank; amount is positive;
 * currency is supported by the implementation.
 * Postconditions on success: status is SUCCESS, transaction ID is non-blank,
 * and amount/currency match the request.
 * Invariants: result status is never null and a processor never reports success
 * for a non-positive amount.
 */
public interface PaymentProcessor {
    PaymentResult process(PaymentRequest request);
    String getProcessorName();
}
