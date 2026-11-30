package case2;

/** Client depends on the withdrawal capability, not concrete account classes. */
public final class WithdrawalService {
    public void withdraw(WithdrawableAccount account, long amountPaise) {
        if (account == null) throw new IllegalArgumentException("Withdrawable account is required");
        account.withdraw(amountPaise);
    }
}
