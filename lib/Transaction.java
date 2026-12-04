import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Transaction {
    private static int counter = 1;

    private final int transactionId;
    private final LibraryUser user;
    private final Book book;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;

    public Transaction(LibraryUser user, Book book) {
        this.transactionId = counter++;
        this.user = user;
        this.book = book;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(user.getLoanDays());
    }

    public int getTransactionId() { return transactionId; }
    public LibraryUser getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDate getDueDate() { return dueDate; }
    public double getFine() { return fine; }
    public boolean isReturned() { return returnDate != null; }

    /** Marks the book returned on the given date and calculates the fine. */
    public void returnBook(LocalDate date) {
        this.returnDate = date;
        long lateDays = ChronoUnit.DAYS.between(dueDate, date);
        this.fine = lateDays > 0 ? lateDays * user.getFinePerDay() : 0;
        book.setAvailable(true);
    }

    public void returnBook() { returnBook(LocalDate.now()); }

    public void displayDetails() {
        System.out.printf("Txn #%d | User: %d (%s) | Book: %d (%s) | Issued: %s | Due: %s | %s | Fine: Rs.%.2f%n",
                transactionId, user.getUserId(), user.getName(), book.getBookId(), book.getTitle(),
                issueDate, dueDate,
                isReturned() ? "Returned: " + returnDate : "Not returned",
                fine);
    }
}
