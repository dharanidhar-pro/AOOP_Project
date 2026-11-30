package case2;

/** Savings account keeps a configured minimum balance after withdrawal. */
public final class SavingsAccount extends BankAccount implements WithdrawableAccount {
    private final long minimumBalancePaise;

    public SavingsAccount(String number, long openingBalance, long minimumBalance) {
        super(number, openingBalance);
        if (minimumBalance < 0 || openingBalance < minimumBalance) {
            throw new IllegalArgumentException("Opening balance must meet minimum balance");
        }
        this.minimumBalancePaise = minimumBalance;
    }

    @Override
    public void withdraw(long amountPaise) {
        if (amountPaise <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
        if (balancePaise - amountPaise < minimumBalancePaise) {
            throw new IllegalStateException("Minimum savings balance would be breached");
        }
        balancePaise -= amountPaise;
    }
}
