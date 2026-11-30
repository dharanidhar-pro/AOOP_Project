# Case Study 1 – Smart Parking Management System
**Module:** M3 – Design by Contract  
**Language:** Java 17+

## Problem and implementation
`SpotAllocator` defines the contract for allocating an eligible, available parking spot to a vehicle. Three conforming implementations use different allocation strategies:
1. `FirstFitSpotAllocator` – selects the first eligible available spot.
2. `VehicleSpecificSpotAllocator` – selects an eligible spot with the closest vehicle-type match.
3. `LeastOccupiedZoneSpotAllocator` – selects an eligible spot in the least occupied zone.

`SaboteurSpotAllocator` is deliberately defective: it returns a ticket without reserving the spot. The common contract suite detects the missing state change.

## Q1. Preconditions, postconditions and class invariants
### Preconditions (caller obligations)
- The vehicle argument is not `null`.
- The vehicle registration number is non-blank.
- The parking lot argument is not `null`.
- The lot contains valid spots with unique spot identifiers.
- The caller requests allocation only for a vehicle that is eligible under the published vehicle/spot restrictions.

### Postconditions (implementer obligations on success)
- A successful result contains a non-null ticket.
- The ticket refers to exactly one spot in the supplied lot.
- The allocated spot changes from available to occupied.
- The spot records the vehicle registration number.
- The ticket records the same vehicle and spot identifiers returned by the allocation operation.

If no eligible spot exists, the result is empty and the lot remains unchanged.

### Class invariants
- Total capacity is non-negative and equals the number of registered spots.
- A spot is either available or occupied; it cannot be both.
- An occupied spot has exactly one vehicle registration number.
- An available spot has no vehicle registration number.
- Spot identifiers are unique within a lot.
- A spot's supported vehicle types are non-empty.

## Q2. SpotAllocator Java interface contract
See `src/case1/SpotAllocator.java`. Its Javadoc documents caller preconditions, successful and unsuccessful postconditions, invariants, and six additional clauses: determinism for a fixed strategy/order, no partial reservation on failure, no duplicate occupancy, no mutation of vehicle identity, no hidden I/O, and a stable empty result when no spot fits.

## Q3. Three implementations
The three implementations share the same interface and use the same `ParkingLot.reserve(...)` operation. Their selection strategies differ, but none weakens the contract. Strategy differences affect which eligible spot is selected, not whether the allocation is valid.

## Q4. Common contract-testing suite and saboteur
Run `case1.ContractTestSuite`. It executes the same tests against all three valid allocators and expects them to pass. It then executes the same postcondition checks against the saboteur and expects the suite to report a contract violation. The tests check successful allocation, unavailable capacity, vehicle restrictions, and unchanged state after failure.

## Q5. Caller vs implementer violations
| Violation | Responsibility | Reason |
|---|---|---|
| Passing a null vehicle | Caller | Violates a documented precondition |
| Passing a blank registration | Caller | Invalid request data |
| Passing a null lot | Caller | Violates a documented precondition |
| Returning a ticket for a spot not in the lot | Implementer | Violates the success postcondition |
| Returning success without reserving the spot | Implementer | Violates the success postcondition |
| Reserving a spot for an unsupported vehicle | Implementer | Violates the eligibility rule |
| Leaving a spot occupied after reporting failure | Implementer | Violates the no-partial-change clause |

## Run
From this folder:
```bash
javac -d out src/case1/*.java
java -cp out case1.ContractTestSuite
java -cp out case1.ParkingDemo
```
