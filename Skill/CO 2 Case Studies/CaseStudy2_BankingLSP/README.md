# Case Study 2 – Online Banking System (Liskov Substitution Principle)
**Module:** M3 – LSP | **Language:** Java 17+

## Design summary
`BankAccount` is the common abstraction for account identity, deposits and balance queries. Withdrawal is a separate capability (`WithdrawableAccount`) rather than a method that every account must pretend to support. Savings and Current accounts implement that capability; Fixed Deposit accounts do not expose an unsupported withdrawal operation through the common parent type.

## Q1. Applying LSP
The Liskov Substitution Principle says an object of a subtype must be usable wherever its parent abstraction is expected without breaking the correctness promised by that abstraction. All three account types can be passed to `AccountSummaryService` and support the common deposit/balance contract. Only accounts that genuinely support withdrawal implement `WithdrawableAccount`.

## Q2. Preconditions and postconditions
An overriding method must not strengthen preconditions (demand more from callers) and must not weaken postconditions (promise less than the parent). It may accept broader inputs and provide stronger guarantees.
- Bad example: parent `withdraw(amount)` accepts any positive amount, but Savings override additionally requires a minimum balance without that rule being part of the parent contract.
- Good design: withdrawal rules are expressed in the `WithdrawableAccount` contract and are consistent across its implementations. Fixed Deposit is not forced to implement a meaningless withdrawal method.

## Q3. Four LSP warning signals
1. Unexpected exception: an override throws `UnsupportedOperationException` for a method the parent promises to support.
2. Empty override: an override silently does nothing, violating the expected postcondition.
3. Additional precondition: a subtype rejects valid inputs accepted by the parent contract.
4. `instanceof` branching: callers must know concrete subtype details, showing the abstraction is not expressing the needed capability.

## Q4. Redesigned hierarchy
- `BankAccount`: stable identity, deposit, and balance.
- `SavingsAccount`: common account plus withdrawal capability and minimum-balance rule.
- `CurrentAccount`: common account plus withdrawal capability and overdraft limit.
- `FixedDepositAccount`: common account with deposit and maturity information; no fake withdrawal implementation.
- `WithdrawableAccount`: explicit role interface for accounts that support withdrawals.

## Q5. Substitutability tests
`LspContractTest` verifies the common contract for all account types and separately verifies withdrawal capability for Savings and Current accounts. `LspViolationDemo` shows a defective subclass that throws unexpectedly and explains why the calling application fails.

## Run
```bash
javac -d out src/case2/*.java
java -cp out case2.LspContractTest
java -cp out case2.LspViolationDemo
```
