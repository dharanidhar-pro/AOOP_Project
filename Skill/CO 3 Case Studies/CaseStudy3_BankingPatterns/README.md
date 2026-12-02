# CASE STUDY 3 – BANKING APPLICATION
## Aim
Integrate different payment gateways and structure transaction processing with structural and behavioural design patterns.

## Q1. Adapter for two gateways
`ProviderOne` exposes `makePayment`, while `ProviderTwo` exposes `debitCustomer` and returns an integer status. `ProviderOneAdapter` and `ProviderTwoAdapter` translate both APIs into the domain `PaymentGateway.charge(accountReference, amountInPaise)`. The domain therefore uses one vocabulary and is insulated from vendor method names/data formats.

## Q2. Decorator and Proxy transaction stack
The processing stack uses `AuditDecorator` and `ValidationDecorator` around `PaymentStep`. Decorator order is observable: `Audit(Validation(Payment))` logs the attempt even if validation rejects it. `Validation(Audit(Payment))` would not enter the audit decorator when validation fails. `RetryDecorator` documents why retries require idempotency and bounded backoff. A **Proxy** controls access to one target (e.g. authorization, remote access or lazy loading); a **Facade** offers one simplified entry point to a group of subsystem services. They solve different problems.

## Q3. Composite, Flyweight and Bridge
`AccountComponent` is the common component. `BankAccount` is a leaf and `AccountGroup` is a composite whose balance is the sum of children. A tree-based Composite is inappropriate when the domain is a graph with shared nodes/cycles, or when leaf/composite operations are fundamentally different. `CurrencyMetadata` is an immutable Flyweight suitable for sharing across many accounts. `AccountView` is the Bridge abstraction and `AccountRenderer` is the implementation interface; account hierarchy and rendering can vary independently.

## Q4. Five Boolean flags and complete transaction lifecycle
Five independent Boolean flags have `2^5 = 32` possible combinations. A state model is easier to reason about than 32 combinations.

| Current state | Allowed next state(s) | Meaning |
|---|---|---|
| CREATED | VALIDATED, FAILED, CANCELLED | Transaction received |
| VALIDATED | PROCESSING, FAILED, CANCELLED | Input and policy checks passed |
| PROCESSING | COMPLETED, FAILED | Gateway result received |
| COMPLETED | none | Successful terminal state |
| FAILED | none | Failed terminal state |
| CANCELLED | none | Cancelled terminal state |

Examples of invalid flag combinations include COMPLETED and FAILED both true, or PROCESSING and CANCELLED both true. The `Transaction` class enforces the transition table and rejects illegal transitions.

## Q5. Behavioural pattern selection
- **Strategy:** select a payment validation or fraud rule at runtime.
- **Template Method:** preserve a fixed transaction workflow while allowing selected steps to vary.
- **Observer:** publish transaction status to customer notification and monitoring subscribers.
- **Command:** represent payment, reversal or dispute actions as queueable/auditable objects.
- **Chain of Responsibility:** pass a transaction through fraud, balance, compliance and limit checks.
- **Visitor:** add operations over a stable account/transaction object structure without changing each element.
- **Mediator:** coordinate account, payment, monitoring and notification services without direct peer-to-peer dependencies.
Use only patterns justified by actual variation/coordination needs; do not add every pattern merely to demonstrate it.

## Run (Java 17+)
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
java -cp out case3.app.BankingApplication
java -cp out case3.app.BankingTests
```
