package case2;

import java.util.List;

/** Small dependency-free contract test runner for common account behaviour. */
public final class LspContractTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void commonAccountContract(BankAccount account) {
        long before = account.getBalancePaise();
        account.deposit(500);
        check(account.getBalancePaise() == before + 500,
                "deposit postcondition failed for " + account.getClass().getSimpleName());
        check(!new AccountSummaryService().summarize(account).isBlank(),
                "summary should be available for every account");
    }

    public static void main(String[] args) {
        List<BankAccount> accounts = List.of(
                new SavingsAccount("S-101", 10_000, 1_000),
                new CurrentAccount("C-201", 5_000, 20_000),
                new FixedDepositAccount("F-301", 50_000, 2028));

        for (BankAccount account : accounts) {
            commonAccountContract(account);
            System.out.println("[PASS] common contract: " + account.getClass().getSimpleName());
        }

        WithdrawableAccount savings = (WithdrawableAccount) accounts.get(0);
        WithdrawableAccount current = (WithdrawableAccount) accounts.get(1);
        new WithdrawalService().withdraw(savings, 1_000);
        new WithdrawalService().withdraw(current, 1_000);
        check(accounts.get(0).getBalancePaise() == 9_500, "savings withdrawal incorrect");
        check(accounts.get(1).getBalancePaise() == 4_500, "current withdrawal incorrect");
        System.out.println("[PASS] withdrawal capability contract");
        System.out.println("All LSP contract checks passed.");
    }
}
