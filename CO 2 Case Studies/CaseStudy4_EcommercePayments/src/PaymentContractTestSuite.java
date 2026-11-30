package case4;

import java.util.List;
import java.util.function.Supplier;

/** Same contract tests are applied to each processor without changing the tests. */
public final class PaymentContractTestSuite {
    private static int passed;
    private static int failed;

    private static void check(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("[PASS] " + name);
        } catch (Throwable ex) {
            failed++;
            System.out.println("[FAIL] " + name + ": " + ex.getMessage());
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void runContract(String name, Supplier<PaymentProcessor> factory) {
        System.out.println("\nTesting " + name);
        check("valid payment returns complete success result", () -> {
            PaymentProcessor processor = factory.get();
            PaymentRequest request = new PaymentRequest("ORDER-100", 25_000, "INR");
            PaymentResult result = processor.process(request);
            require(result != null, "result is null");
            require(result.getStatus() == PaymentStatus.SUCCESS, "valid payment not successful");
            require(result.getTransactionId() != null && !result.getTransactionId().isBlank(),
                    "success result has no transaction ID");
            require(result.getAmountPaise() == request.getAmountPaise(), "amount changed");
            require(result.getCurrency().equals(request.getCurrency()), "currency changed");
        });
        check("zero amount is rejected", () -> {
            try {
                factory.get().process(new PaymentRequest("ORDER-101", 0, "INR"));
                throw new AssertionError("zero amount was accepted");
            } catch (IllegalArgumentException expected) { }
        });
        check("null request is rejected", () -> {
            try {
                factory.get().process(null);
                throw new AssertionError("null request was accepted");
            } catch (IllegalArgumentException expected) { }
        });
    }

    public static void main(String[] args) {
        List<Supplier<PaymentProcessor>> valid = List.of(
                CreditCardPaymentProcessor::new,
                UpiPaymentProcessor::new,
                NetBankingPaymentProcessor::new);
        for (Supplier<PaymentProcessor> factory : valid) {
            runContract(factory.get().getProcessorName(), factory);
        }
        runContract("Saboteur (expected failures)", SaboteurPaymentProcessor::new);
        System.out.println("\nTest summary: " + passed + " passed, " + failed + " failed.");
        System.out.println("Failures for Saboteur are intentional and demonstrate defect detection.");
    }
}
