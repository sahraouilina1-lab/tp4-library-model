# TP4 – Questions (a) to (f)

## (a) Why is the constructor of Loan not public?

The constructor is private so callers cannot create a loan directly and bypass the business rules. The public operation `Member.borrow(Copy, LocalDate)` checks that the member has not reached the loan limit and that the copy is available before creating the loan. This keeps loan creation under the control of the member operation.

## (b) How does your code guarantee the multiplicity 1..* of the authors of a book? Which multiplicity cannot be guaranteed by constructors, and how could it be checked?

`Book` requires a non-null first author in its constructor, so a book starts with at least one author. The `addAuthor` operation keeps the association synchronized, and the implementation does not provide a removal operation that could leave a book without authors. The opposite `0..*` multiplicity (an author may have zero books) is naturally represented by an initially empty collection. A collection-wide rule such as “at least one author” cannot be enforced by an `Author` constructor because an author can exist before any book; it is enforced from the `Book` side.

## (c) Why do the getters return unmodifiable views of the collections?

Unmodifiable views prevent external code from adding or removing relationships without updating the other side. For example, directly changing an author's book list could make it inconsistent with the book's author list. Changes must go through controlled methods that preserve the model invariants.

## (d) Figure 1 has `isLate() : Boolean`, while the code uses `isLate(LocalDate today)`. Is the diagram wrong?

Not necessarily. The diagram gives the conceptual operation. The implementation accepts `today` explicitly so that the result is deterministic and testable; it also avoids depending directly on the computer's system clock. It returns true from the day after the due date while the loan is still open.

## (e) What happens when a student becomes a teacher? Propose another design.

With separate `StudentMember` and `TeacherMember` subclasses, an existing object cannot simply change its Java runtime class. One alternative is a single `Member` class with a `MemberType` field (or a lending-policy object). The member's type/policy can then be changed while preserving the same member identity and loan history.

## (f) Which associations are bidirectional? What does a bidirectional association cost?

The implementation makes the Book-Author and Book-Copy associations bidirectional, and also keeps the Member-Loan, Copy-Loan, Member-Reservation, and Book-Reservation links accessible from both relevant sides. Bidirectional associations cost extra memory and implementation complexity. Every relationship update must update both ends, otherwise the object graph can become inconsistent.

Navigability Table
Association |End 1 → End 2 (Navigable?)| End 2 → End 1  (Navigable?) |Directionality |Notes / Attributes & Roles |
Member — Loan |Yes (loans) |Yes (member) |Bidirectional 1 to 0..|*
Loan — Copy| Yes (copy)| Yes (loans) |Bidirectional| 0..* to 1|
Book — Copy |Yes (copies)| Yes (book) |Bidirectional| 1 to 0..*|
Book — Author| Yes (authors) |Yes (books)| Bidirectional| 0..* |to 1..*
Member — Reservation| Yes (reservations) |Yes (member) |Bidirectional| 1 to 0..*|
Reservation — Book |Yes (book) |Yes (reservations) |Bidirectional |0..* to 1|