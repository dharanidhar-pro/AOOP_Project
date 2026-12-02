# Case Study 5 – Hospital Management System (SOLID and Design Patterns)
**Module:** M3 – Cost of Change | **Java:** 17+

## Q1. Sources of coupling and cost of change
The original design has one large class handling registration, appointments, billing and reports; direct construction of concrete payment/diagnostic classes; large interfaces that force unrelated methods; and repeated `if/else` or `instanceof` checks for every department or payment type. A new feature therefore requires editing many classes, increases regression risk, and makes isolated tests difficult.

## Q2. SRP and OCP
- Single Responsibility Principle: `PatientRegistrationService` handles registration only; `BillingService` calculates/settles bills only.
- Open/Closed Principle: `PaymentStrategy` permits adding a new payment method without modifying `BillingService`. New strategies implement the interface and are injected.

## Q3. LSP and ISP
`DiagnosticService` is a focused role contract. `BloodTestService` and `ImagingService` can be substituted wherever that service contract is expected. The design does not force a diagnostic service to implement unrelated billing or appointment operations. Small interfaces keep implementations and tests focused.

## Q4. DIP and design patterns
- Dependency Inversion: services depend on `PatientRepository`, `PaymentStrategy` and `DiagnosticService` abstractions, not concrete infrastructure.
- Strategy: `PaymentStrategy` selects a payment behaviour at runtime.
- Factory: `DiagnosticServiceFactory` creates the requested diagnostic implementation.
- Observer: `AppointmentNotifier` publishes appointment events to registered listeners such as email/SMS notification adapters.

## Q5. Architecture comparison
| Concern | Original tightly coupled design | Redesigned design |
|---|---|---|
| Maintainability | Large classes and repeated conditionals | Small classes with one responsibility |
| Testability | Concrete dependencies are difficult to replace | Interfaces allow fakes and isolated tests |
| Extensibility | Existing service code changes for every new type | Add a new strategy/factory mapping or observer |
| Cost of new service | Changes ripple through modules | Implement the required role interface and inject it |

## Run
```bash
javac -d out src/case5/*.java
java -cp out case5.HospitalManagementDemo
java -cp out case5.HospitalContractTest
```
