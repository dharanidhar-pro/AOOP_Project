package case2;

/** Demonstrates how an unexpected exception in a subtype breaks a caller's expectation. */
public final class LspViolationDemo {
    public static void main(String[] args) {
        BadFixedDepositAccount defective = new BadFixedDepositAccount();
        try {
            defective.withdraw(1_000);
            System.out.println("Withdrawal completed");
        } catch (UnsupportedOperationException ex) {
            System.out.println("LSP warning detected: " + ex.getMessage());
            System.out.println("The subtype cannot honour the withdrawal promise.");
        }
        System.out.println("Correct design: do not place unsupported withdrawal in BankAccount.");
    }
}
