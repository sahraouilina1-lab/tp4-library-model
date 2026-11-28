package library.model;
import java.util.Comparator;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private final int year;
    private final List<Author> authors = new ArrayList<>();
    private final List<Copy> copies = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public Book(String isbn, String title, int year, Author firstAuthor) {
        this.isbn = Objects.requireNonNull(isbn, "isbn");
        this.title = Objects.requireNonNull(title, "title");
        if (firstAuthor == null) {
            throw new IllegalArgumentException("A book must have at least one author");
        }
        this.year = year;
        addAuthor(firstAuthor);
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public int getYear() { return year; }

    public List<Author> getAuthors() {
        return Collections.unmodifiableList(authors);
    }

    public List<Copy> getCopies() {
        return Collections.unmodifiableList(copies);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    // Package-private by design: callers add authors through Book.
    void addAuthor(Author author) {
        Objects.requireNonNull(author, "author");
        if (!authors.contains(author)) {
            authors.add(author);
            author.addBook(this);
        }
    }

    void registerCopy(Copy copy) {
        if (!copies.contains(copy)) {
            copies.add(Objects.requireNonNull(copy, "copy"));
        }
    }

    void registerReservation(Reservation reservation) {
    Reservation r = Objects.requireNonNull(reservation, "reservation");
    if (!reservations.contains(r)) {
        reservations.add(r);
    }
    reservations.sort(Comparator.comparing(Reservation::getDate));
}

public Reservation firstReservation() {
    if (reservations.isEmpty()) {
        return null;
    }
    reservations.sort(Comparator.comparing(Reservation::getDate));
    return reservations.get(0);
}
    public int availableCopies() {
        return (int) copies.stream().filter(Copy::isAvailable).count();
    }

    
}
