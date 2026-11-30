# Case Study 3 – University Course Registration System
**Module:** M3 – Interfaces, Abstract Classes and Sealed Classes | **Java:** 17+

## Q1. Interfaces vs abstract vs sealed classes
- Interface: defines a capability/role contract, such as `Registerable`, `Assessable` or `PrerequisiteCheckable`. A class can implement multiple interfaces.
- Abstract class: shares state and common implementation, such as course code, title and credit count in `Course`.
- Sealed class: restricts which direct subclasses may extend it. `Course` is sealed and permits the four course categories listed in the case study.

## Q2. Role-based interfaces
`Registerable` defines registration, `Assessable` defines assessment submission/grade, and `PrerequisiteCheckable` defines prerequisite validation. A course implements only the roles it actually supports. This avoids forcing every course to implement irrelevant operations.

## Q3. Interface Segregation Principle
The design separates registration, assessment and prerequisite responsibilities into small interfaces. A regular course can be registerable and assessable; a research course can additionally check prerequisites. Clients depend only on the role they use, improving isolated unit tests.

## Q4. Sealed hierarchy
`Course` is declared `sealed` and permits `RegularCourse`, `LabCourse`, `ElectiveCourse` and `ResearchCourse`. This makes the set of direct course categories explicit and enables exhaustive reasoning over the supported course types. Add a new direct course category by updating the permits list and adding the new class.

## Q5. Design evaluation
- Extensibility: add a new role by introducing an interface; add a new direct course category by changing the sealed permits list.
- Coupling: clients depend on role interfaces rather than concrete course classes.
- Maintainability: shared course identity and credits live in one abstract base.
- Cost of change: a new course type requires a new permitted subtype and only the role interfaces it needs; unrelated clients remain unchanged.

## Run
```bash
javac -d out src/case3/*.java
java -cp out case3.CourseRegistrationDemo
java -cp out case3.CourseContractTest
```
