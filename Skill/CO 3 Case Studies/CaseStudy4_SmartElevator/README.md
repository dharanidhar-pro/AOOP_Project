# CASE STUDY 4 – SMART ELEVATOR MANAGEMENT SYSTEM
## Aim
Replace Boolean-flag control with explicit states, events, behavioural patterns, functional interfaces and safe request processing.

## Q1. Four Boolean flags and state-transition table
Four independent Boolean flags (`isMoving`, `isDoorOpen`, `isEmergency`, `isMaintenanceMode`) produce `2^4 = 16` combinations. Many are invalid, such as moving while the door is open, or normal movement while emergency/maintenance is active.

| Current state | Event/guard | Next state | Action |
|---|---|---|---|
| IDLE | request higher floor | MOVING_UP | Begin upward movement |
| IDLE | request lower floor | MOVING_DOWN | Begin downward movement |
| MOVING_UP/DOWN | destination reached | DOOR_OPEN | Stop and open doors |
| DOOR_OPEN | door cycle complete | IDLE | Close doors and wait |
| IDLE | emergency activated | EMERGENCY | Stop and notify |
| MOVING_UP/DOWN | emergency activated | EMERGENCY | Stop immediately and notify |
| IDLE | maintenance authorised | MAINTENANCE | Disable passenger requests |
| EMERGENCY | reset and safety check passed | IDLE | Resume service |
| MAINTENANCE | maintenance completed | IDLE | Return to service |

The Java enum represents mutually exclusive states. A production controller must additionally model door obstruction, braking, sensor feedback and safety-certified hardware interlocks.

## Q2. Strategy, Template Method and sealed-class switch
- **Strategy:** movement algorithm is supplied as an object and can be changed at runtime. Binding is runtime; multiple independent axes (movement policy, scheduling policy) can be composed. Good for interchangeable algorithms.
- **Template Method:** a base class fixes the request workflow and subclasses override selected steps. Binding is primarily through inheritance/compile-time class selection. It is useful when the workflow is stable but a few steps vary.
- **Sealed-class switch:** state variants are a closed set; a switch can handle them exhaustively. Binding occurs at the switch call and all state-specific logic is centralised. It is maintainable for a small closed model but can become a large conditional if variation grows.
The included implementation uses an explicit enum state machine and a `MovementStrategy` functional interface as the extension point.

## Q3. Observer events and four publishing decisions
`EventPublisher` maintains subscribers and sends `ElevatorEvent` objects to them.
1. **Event ownership:** elevator domain owns event meaning and event data; publisher only distributes.
2. **Delivery guarantees:** this sample is synchronous, in-memory and best-effort. A real safety/audit event may require durable delivery and retry.
3. **Ordering:** this sample preserves listener iteration order for each synchronous publish. Concurrent publishers would need an explicit ordering policy.
4. **Subscriber lifecycle:** `subscribe` and `unsubscribe` are explicit; production code should also handle subscriber exceptions and prevent leaks.
Events are raised for moving, arrival, doors, idle, emergency and maintenance.

## Q4. Command, Chain of Responsibility and functional interfaces
`RequestFloorCommand` encapsulates a floor request. `RequestValidationChain` passes it through `FloorRangeCheck` and `ElevatorAvailableCheck`; a failure stops the chain. Functional interfaces:
- `Predicate<Integer>` checks whether a floor is valid.
- `Function<Integer,String>` converts a floor number into a label.
- `Consumer<String>` displays a message.
- `Supplier<String>` produces the current status without an input.
Lambdas provide concise implementations where a named class would add no value.

## Q5. Streams and parallelStream
Stream intermediate operations are lazy; they execute only when a terminal operation is invoked. A stream is single-use and cannot be consumed twice. `parallelStream()` divides work across threads and introduces shared-state races, ordering changes, thread-safety requirements and harder failure handling. Elevator requests are order-dependent and safety-sensitive, so a sequential stream/event queue is generally safer. Parallel streams are appropriate only for independent, side-effect-free analytics (e.g. offline statistics), not physical control commands.

## Run (Java 17+)
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
java -cp out case4.app.ElevatorApplication
java -cp out case4.app.ElevatorTests
```
