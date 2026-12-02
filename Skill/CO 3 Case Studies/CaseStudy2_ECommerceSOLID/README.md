# CASE STUDY 2 – E-COMMERCE PLATFORM
## Aim
Refactor a large `OrderManager` using SOLID principles and suitable creational patterns.

## Q1. Design autopsy: SRP, OCP and commit history
The described `OrderManager` creates products, processes payments, calculates discounts, generates invoices and schedules delivery. It has several independent reasons to change, violating **Single Responsibility Principle (SRP)**. Adding a new payment/product/delivery type by editing conditionals violates **Open/Closed Principle (OCP)**. Split these concerns behind small interfaces and add implementations rather than repeatedly editing the coordinator.

Commit history helps discover the correct axis of change: group commits by the files and requirements that change together. If payment-provider changes repeatedly touch the same group of classes, payment integration is a separate axis. Do not infer the actual commit clusters without repository history.

## Q2. LSP and ISP for payment and discount
**Liskov Substitution Principle:** any `PaymentProcessor` must honour the same contract: accept a valid order and amount, return a receipt, and not silently change caller expectations. The checkout service must not need `if (payment instanceof Upi...)` branches. Discount policies must return a valid amount between zero and the subtotal.

**Interface Segregation Principle:** do not force a payment-only class to implement refunds, chargebacks and delivery operations. The code separates `PaymentProcessor`, `RefundProcessor`, `DeliveryService` and `DiscountPolicy`. LSP and ISP protect callers because callers rely on stable, small behavioural contracts rather than implementation details.

## Q3. Inheritance versus composition
There are 3 payment methods and 4 delivery methods: `3 × 4 = 12` combinations. An inheritance design can require up to twelve combined subclasses (or a complicated hierarchy). Composition stores one `PaymentProcessor` and one `DeliveryService` in the checkout service, so each axis varies independently. The included UPI, card and COD adapters demonstrate three payment options; a new delivery adapter can be added without changing payment classes.

## Q4. Factory Method, Abstract Factory and Builder
- **Factory Method:** `ProductFactory.create(...)` centralises creation and validation of a product.
- **Abstract Factory:** `CatalogueFamilyFactory` creates a family of related products (primary item, accessory and bundle). `ElectronicsCatalogueFactory` is one family.
- **Builder:** `OrderBuilder` assembles an order with a required ID and one or more products, keeping construction readable.
Use these patterns only when creation has variation, family consistency or many optional parts. A simple constructor is better for a small immutable object with no creation complexity.

## Q5. Singleton, Prototype, Object Pool and DI
- **Singleton:** one globally accessible instance. Costs: global state, hidden dependencies, difficult test isolation/mocking, and lifecycle/shutdown complexity.
- **Prototype:** copy a configured object when a similar new instance is needed.
- **Object Pool:** reuse expensive, bounded resources such as database connections; unnecessary for cheap objects.
- **Dependency Injection:** supply collaborators and lifetimes from a composition root. It makes implementations replaceable and tests easier. The application uses constructor injection.

## Run (Java 17+)
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
java -cp out case2.app.ECommerceApplication
java -cp out case2.app.ECommerceTests
```
