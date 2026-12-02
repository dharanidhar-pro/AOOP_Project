package case2;

/** Client depends only on the common parent abstraction. */
public final class AccountSummaryService {
    public String summarize(BankAccount account) {
        if (account == null) throw new IllegalArgumentException("Account is required");
        return account.getAccountNumber() + " balance=" + account.getBalancePaise() + " paise";
    }
}
