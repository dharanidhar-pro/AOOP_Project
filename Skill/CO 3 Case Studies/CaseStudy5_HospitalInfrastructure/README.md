# CASE STUDY 5 – HOSPITAL INFRASTRUCTURE MANAGEMENT
## Aim
Refactor a large hospital management class, remove anti-patterns, introduce suitable patterns, and validate design rules with annotations and reflection.

## Q1. Design autopsy: three anti-patterns
- **God Class:** the described `HospitalManagement` handles facilities, equipment, maintenance, diagnostics and notifications. It has many reasons to change, attracts dependencies and creates a large blast radius.
- **Anaemic Domain Model:** business objects mainly store data while rules are implemented elsewhere. This scatters invariants and makes invalid state changes easier.
- **Pattern-itis:** patterns are introduced without a real requirement. Extra interfaces, factories and wrappers increase indirection, coupling and cognitive load without adding useful flexibility.

## Q2. Five-commit refactoring strategy and characterization tests
1. **Commit 1 – Characterize:** add tests around existing observable behaviour: request creation, assignment/completion rules, facility counts and diagnostic outcomes.
2. **Commit 2 – Extract maintenance:** move maintenance request lifecycle and repository operations into `MaintenanceService`.
3. **Commit 3 – Extract facility/diagnostic modules:** model facility hierarchy independently and define a diagnostic gateway port.
4. **Commit 4 – Invert dependencies:** implement the external lab adapter and inject repository/gateway dependencies through constructors.
5. **Commit 5 – Validate and simplify:** add annotation/reflection checks, remove duplicated code and remove abstractions that do not serve a real variation.

Run characterization tests after each commit. They capture existing outputs and state transitions before refactoring; a failing test signals an accidental behavioural change. In a real legacy project, the initial tests must be written against the actual old system. This supplied sample demonstrates the refactored behaviour and test structure.

## Q3. Composite facility and Adapter–Decorator–Proxy gateway stack
`FacilityComponent` is the Component interface; `Room` is a Leaf; `FacilityGroup` is a Composite containing wards/buildings/rooms. `DiagnosticLabAdapter` converts a vendor-specific `inspectDevice` call into the domain `DiagnosticGateway`. `AuditDiagnosticDecorator` adds audit behaviour without changing the core service. `AuthorisationProxy` checks access and input before delegating.

Construction is performed in `HospitalApplication` (the composition root). Long-lived stateless services/adapters may be application-scoped; patient/equipment request data should be request-scoped and not stored in shared singleton fields. A construction family is useful only if multiple related implementations must be selected together. The processing stages are authorization → audit start → adapter/gateway call → audit completion.

## Q4. Custom annotation, Reflection and build-failing design test
The project defines runtime annotations `@DomainService` and `@SingleResponsibility`. `DesignRuleValidator` uses Java Reflection to require `@DomainService` and a final class. `HospitalTests` checks that the annotated service passes and an unannotated class fails validation. A build pipeline can run this test and fail if a design rule is violated. Annotations should describe/validate architecture; they should not be used to add unnecessary runtime branching.

## Q5. Evaluate design and YAGNI
- **Coupling:** count direct collaborators and concrete infrastructure references; prefer narrow interfaces.
- **Cohesion:** check whether class methods serve one purpose and share related data.
- **Dependency direction:** domain rules depend on domain abstractions; adapters implement ports.
- **Testability:** replace external lab/repository with fakes and test domain behaviour without infrastructure.
- **Change blast radius:** count classes/modules/tests that change for a single requirement and estimate effort.
- **No pattern is often best:** a simple constructor, method or direct call is appropriate when there is one stable implementation and no meaningful variation.
- **YAGNI:** do not build speculative plugin systems, factories or abstractions until a real requirement justifies them.

## Run (Java 17+)
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
java -cp out case5.app.HospitalApplication
java -cp out case5.app.HospitalTests
```
