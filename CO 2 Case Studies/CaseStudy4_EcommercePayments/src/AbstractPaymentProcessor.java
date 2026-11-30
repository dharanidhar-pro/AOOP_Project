package case4;

import java.util.UUID;

/** Shared validation and result creation keeps implementations consistent. */
public abstract class AbstractPaymentProcessor implements PaymentProcessor {
    private final String processorName;

    protected AbstractPaymentProcessor(String processorName) {
        if (processorName == null || processorName.isBlank()) {
            throw new IllegalArgumentException("Processor name is required");
        }
        this.processorName = processorName;
    }

    @Override
    public final String getProcessorName() { return processorName; }

    @Override
    public final PaymentResult process(PaymentRequest request) {
        validate(request);
        return new PaymentResult(PaymentStatus.SUCCESS, UUID.randomUUID().toString(),
                request.getAmountPaise(), request.getCurrency(),
                "Payment processed using " + processorName);
    }

    protected void validate(PaymentRequest request) {
        if (request == null) throw new IllegalArgumentException("Payment request is required");
        if (request.getReference() == null || request.getReference().isBlank()) {
            throw new IllegalArgumentException("Payment reference is required");
        }
        if (request.getAmountPaise() <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        if (!"INR".equals(request.getCurrency())) {
            throw new IllegalArgumentException("Only INR is supported in this exercise");
        }
    }
}
