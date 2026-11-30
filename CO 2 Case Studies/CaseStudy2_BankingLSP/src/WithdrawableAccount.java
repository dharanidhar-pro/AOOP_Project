package case2;

/** Capability contract for account types that support withdrawals. */
public interface WithdrawableAccount {
    /**
     * Precondition: amountPaise must be positive.
     * Postcondition: on success, balance decreases by exactly amountPaise.
     * A rejected withdrawal must leave the balance unchanged.
     */
    void withdraw(long amountPaise);
}
