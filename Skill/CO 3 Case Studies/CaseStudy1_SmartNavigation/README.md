# CASE STUDY 1 – SMART NAVIGATION SYSTEM
**Module:** M4 – Failure as a First-Class Design Concern

## Aim
Measure the change blast radius of the original `NavigationManager` and redesign the system with Dependency Inversion, ports and adapters, a composition root, and the Law of Demeter.

## Q1. Change blast radius analysis
The original `NavigationManager` mixes GPS communication, database access, route calculation and delivery notifications. Each responsibility is an independent reason for change.

A practical measurement sheet is:

| Measure | How to calculate | Example interpretation |
|---|---|---|
| Affected classes | Count classes that must be edited for one change | If a GPS vendor change touches `NavigationManager`, `DeliveryController` and `TrackingView`, affected classes = 3 |
| Dependency depth | Longest chain of dependent classes from the changed component | `GPS -> NavigationManager -> DeliveryService -> Controller` has depth 3 edges |
| Dependent modules | Count separately deployable/compilable modules that depend on the changed component | API, tracking, delivery and reporting = 4 modules |
| Modification effort | Sum estimated analysis + code + test + review hours | Example: 2h analysis + 3h code + 3h tests + 1h review = 9h |

These numbers are an **illustrative measurement method**, not facts about an unseen legacy codebase. For a real autopsy, inspect the source and commit history, count actual dependants, and record the estimates. A weighted blast-radius score can be calculated as `A × D × M × E` after normalising the units, or the four measures can be reported separately. Higher values predict more regression risk and maintenance cost.

## Q2. Coupling, cohesion and method-field matrix
The monolithic manager is likely to exhibit:
- **Content coupling:** one component relies on internal details of another.
- **Common coupling:** several classes share mutable global data/configuration.
- **Control coupling:** callers pass flags that decide another component's internal path.
- **Stamp coupling:** a large data object is passed although only a few fields are needed.
- **Data coupling:** simple parameters are passed; this is usually preferable to the forms above.

Separate GPS, routing, persistence and notification responsibilities. A focused class has high cohesion because its methods work toward one purpose.

Illustrative method-field matrix for the old manager (X = method uses field):

| Method | gpsClient | database | routeEngine | notifier |
|---|---:|---:|---:|---:|
| readLocation | X | | | |
| calculateRoute | X | | X | |
| saveRoute | | X | | |
| notifyDriver | | | | X |

The matrix shows unrelated concerns concentrated in one class. In the new design each adapter/service owns only the fields needed for its responsibility.

## Q3. Dependency Inversion redesign
The domain defines ports: `GpsPort`, `RoutePlannerPort`, `RouteRepositoryPort` and `DeliveryNotifierPort`. Infrastructure adapters (`FakeGpsAdapter`, `SimpleRoutePlanner`, `InMemoryRouteRepository`, `ConsoleDeliveryNotifier`) implement those interfaces. `NavigationService` imports the ports and domain objects only. Source-code dependencies therefore point inward: infrastructure depends on domain contracts, not the other way around.

## Q4. Composition root and delete-the-infrastructure test
`NavigationApplication.main` is the composition root. It creates concrete adapters and injects them into `NavigationService`. The demo uses fake GPS and in-memory persistence, so no GPS hardware or database is needed.

**Delete-the-infrastructure test:** temporarily remove or exclude vendor/database adapter implementations. The domain and its tests should still compile when test doubles implement the ports. This proves the business rules are not coupled to the infrastructure. The supplied test does exactly this by injecting a fake GPS, in-memory repository and lambda notifier.

## Q5. Law of Demeter
A navigation class should not traverse another object's internal object graph, e.g. `delivery.getCustomer().getAddress().getCity()`. Every chained getter exposes knowledge of the internal structure and makes callers sensitive to refactoring. `Customer.deliveryCity()` lets the customer provide the information directly. `Customer` and `Address` are included as a small Java example.

## Run in VS Code (Java 17+)
Open this case-study folder as the VS Code workspace, then run in PowerShell:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
java -cp out case1.app.NavigationApplication
java -cp out case1.app.NavigationTests
```
