package case2;

/** Fixed deposit supports the common account contract but has no ordinary withdrawal capability. */
public final class FixedDepositAccount extends BankAccount {
    private final int maturityYear;

    public FixedDepositAccount(String number, long principalPaise, int maturityYear) {
        super(number, principalPaise);
        if (maturityYear < 2024) throw new IllegalArgumentException("Invalid maturity year");
        this.maturityYear = maturityYear;
    }

    public int getMaturityYear() { return maturityYear; }
}
