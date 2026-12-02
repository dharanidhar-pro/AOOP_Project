package case2;

/**
 * Deliberately defective illustration: this design should NOT be used.
 * It inherits a hypothetical parent withdrawal promise but cannot honour it.
 */
public final class BadFixedDepositAccount {
    public void withdraw(long amountPaise) {
        throw new UnsupportedOperationException("Fixed deposit cannot be withdrawn this way");
    }
}
