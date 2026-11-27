package library.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class Member {
    private final String memberNumber;
    private final String name;
    private final String email;
    private final List<Loan> loans = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    protected Member(String memberNumber, String name, String email) {
        this.memberNumber = Objects.requireNonNull(memberNumber, "memberNumber");
        this.name = Objects.requireNonNull(name, "name");
        this.email = Objects.requireNonNull(email, "email");
    }

    public String getMemberNumber() { return memberNumber; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public abstract int maxLoans();

    public boolean canBorrow() {
        long activeLoans = loans.stream().filter(loan -> !loan.isClosed()).count();
        return activeLoans < maxLoans();
    }

    public Loan borrow(Copy copy, LocalDate startDate) {
        Objects.requireNonNull(copy, "copy");
        Objects.requireNonNull(startDate, "startDate");
        if (!canBorrow()) {
            throw new IllegalStateException("Member has reached the maximum number of active loans");
        }
        if (!copy.isAvailable()) {
            throw new IllegalStateException("Copy is not available");
        }
        Loan loan = Loan.create(this, copy, startDate);
        loans.add(loan);
        copy.registerLoan(loan);
        return loan;
    }

    public Reservation reserve(Book book, LocalDate date) {
        Objects.requireNonNull(book, "book");
        Objects.requireNonNull(date, "date");
        Reservation reservation = Reservation.create(this, book, date);
        reservations.add(reservation);
        book.registerReservation(reservation);
        return reservation;
    }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }
}
