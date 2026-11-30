package case2;

/** Current account supports withdrawals up to its agreed overdraft limit. */
public final class CurrentAccount extends BankAccount implements WithdrawableAccount {
    private final long overdraftLimitPaise;

    public CurrentAccount(String number, long openingBalance, long overdraftLimit) {
        super(number, openingBalance);
        if (overdraftLimit < 0) throw new IllegalArgumentException("Overdraft cannot be negative");
        this.overdraftLimitPaise = overdraftLimit;
    }

    @Override
    public void withdraw(long amountPaise) {
        if (amountPaise <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
        if (amountPaise > balancePaise + overdraftLimitPaise) {
            throw new IllegalStateException("Overdraft limit exceeded");
        }
        balancePaise -= amountPaise;
    }
}
