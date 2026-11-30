package case2;

/** Stable parent abstraction: all account types can accept deposits and report balances. */
public abstract class BankAccount {
    private final String accountNumber;
    protected long balancePaise;

    protected BankAccount(String accountNumber, long openingBalancePaise) {
        if (accountNumber == null || accountNumber.isBlank() || openingBalancePaise < 0) {
            throw new IllegalArgumentException("Invalid account details");
        }
        this.accountNumber = accountNumber;
        this.balancePaise = openingBalancePaise;
    }

    public final String getAccountNumber() { return accountNumber; }

    /** Pre: amountPaise > 0. Post: balance increases by exactly amountPaise. */
    public void deposit(long amountPaise) {
        if (amountPaise <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balancePaise = Math.addExact(balancePaise, amountPaise);
    }

    public final long getBalancePaise() { return balancePaise; }
}
