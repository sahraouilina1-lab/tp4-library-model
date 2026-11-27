# TP4 – From Class Diagrams to Java

Java 17 / Maven / JUnit 5 implementation of the library model from the supplied TP4 handout.

## Project structure

- `src/main/java/library/model/` – domain classes.
- `src/test/java/library/model/ModelTest.java` – JUnit 5 tests.
- `uml/library-model.puml` – domain model.
- `uml/library-design.puml` – design class diagram (operations, role names and Java types).
- `uml/object-diagram.puml` – object snapshot for Part E.
- `ANSWERS.md` – answers to questions (a)–(f).

## Run tests

From this folder, run:

```bash
mvn test
```

Use JDK 17 or later. Open the `.puml` files with the PlantUML extension in VS Code or another PlantUML-compatible tool, then export each diagram as PNG.

## Important design choices

- `Book` and `Author` keep both sides of their many-to-many association synchronized.
- A `Book` must be created with at least one author.
- `Loan` has a private constructor; `Member.borrow(...)` is the public creation operation.
- `Reservation` is created through `Member.reserve(...)`.
- Collections are exposed as unmodifiable views.
- Loan due date is 14 days after the start date. A loan is late starting the day after its due date.
- `Copy.markLost()` is permitted only while the copy is available.
