# Case Study 4 – E-Commerce Order Processing (Contract Testing)
**Module:** M3 – Contract Testing and Debugging | **Java:** 17+

## Q1. PaymentProcessor contract
Preconditions: request is non-null; amount is greater than zero; currency is supported; payment reference is non-blank.
Postconditions: a successful result contains a non-blank transaction ID; a failed result has a failure message; the processor never reports success for an invalid amount; each request reference is handled at most once by this in-memory example.
Invariants: processor name is non-blank; result status is never null; amount and currency are preserved in the result.

## Q2. Three implementations
`CreditCardPaymentProcessor`, `UpiPaymentProcessor` and `NetBankingPaymentProcessor` implement the same `PaymentProcessor` interface. Each validates the common request and creates a successful result for a valid request. The implementations differ only in their channel label.

## Q3. Reusable contract-testing suite
`PaymentContractTestSuite` accepts a `Supplier<PaymentProcessor>` and runs identical tests against all implementations. It checks valid payment, invalid zero/negative amount rejection, null request rejection, and result data. The suite does not need implementation-specific test logic.

## Q4. Runtime errors and responsibility
- `NullPointerException`: often caused by implementer dereferencing a null request without validating it, or caller passing null when the contract forbids it.
- `IllegalArgumentException`: caller responsibility when a documented precondition is violated.
- Incorrect success status for zero amount: implementer postcondition violation.
- Missing transaction ID on success: implementer postcondition violation.
- `ClassCastException`: design/caller defect caused by unsafe concrete-type assumptions.
Responsibility is determined by comparing the actual behaviour with the documented preconditions and postconditions.

## Q5. Design autopsy
`SaboteurPaymentProcessor` deliberately returns `SUCCESS` for a zero amount and omits the transaction ID. The reusable suite detects both postcondition violations. The corrected processors call common validation and return complete results.

## Run
```bash
javac -d out src/case4/*.java
java -cp out case4.PaymentContractTestSuite
java -cp out case4.PaymentDemo
```
