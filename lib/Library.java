import java.time.LocalDate;
import java.util.ArrayList;

public class Library implements LibraryOperations {
    private final ArrayList<Book> books = new ArrayList<>();
    private final ArrayList<LibraryUser> users = new ArrayList<>();
    private final ArrayList<Transaction> transactions = new ArrayList<>();

    // ---------- helpers ----------
    private Book findBook(int id) {
        for (Book b : books) if (b.getBookId() == id) return b;
        return null;
    }
    private LibraryUser findUser(int id) {
        for (LibraryUser u : users) if (u.getUserId() == id) return u;
        return null;
    }
    private Transaction findActiveTransaction(int bookId) {
        for (Transaction t : transactions)
            if (t.getBook().getBookId() == bookId && !t.isReturned()) return t;
        return null;
    }
    private int activeLoans(int userId) {
        int count = 0;
        for (Transaction t : transactions)
            if (t.getUser().getUserId() == userId && !t.isReturned()) count++;
        return count;
    }

    // ---------- books ----------
    @Override
    public boolean addBook(Book book) {
        if (findBook(book.getBookId()) != null) {
            System.out.println("A book with this ID already exists!");
            return false;
        }
        books.add(book);
        System.out.println("\nBook Added Successfully!");
        return true;
    }

    @Override
    public void viewAllBooks() {
        if (books.isEmpty()) { System.out.println("No books in the library."); return; }
        for (Book b : books) b.displayDetails();
    }

    @Override
    public void searchBook(String keyword) {
        boolean found = false;
        for (Book b : books) {
            boolean idMatch = String.valueOf(b.getBookId()).equals(keyword);
            boolean titleMatch = b.getTitle().toLowerCase().contains(keyword.toLowerCase());
            if (idMatch || titleMatch) { b.displayDetails(); found = true; }
        }
        if (!found) System.out.println("No matching book found.");
    }

    @Override
    public boolean updateBook(int bookId, String newTitle, String newAuthor) {
        Book b = findBook(bookId);
        if (b == null) { System.out.println("Book not found!"); return false; }
        if (!newTitle.isBlank()) b.setTitle(newTitle);
        if (!newAuthor.isBlank()) b.setAuthor(newAuthor);
        System.out.println("\nBook Updated Successfully!");
        return true;
    }

    @Override
    public boolean deleteBook(int bookId) {
        Book b = findBook(bookId);
        if (b == null) { System.out.println("Book not found!"); return false; }
        if (!b.isAvailable()) { System.out.println("Cannot delete: book is currently issued."); return false; }
        books.remove(b);
        System.out.println("\nBook Deleted Successfully!");
        return true;
    }

    // ---------- users ----------
    @Override
    public boolean registerUser(LibraryUser user) {
        if (findUser(user.getUserId()) != null) {
            System.out.println("A user with this ID already exists!");
            return false;
        }
        users.add(user);
        System.out.println("\nUser Registered Successfully!");
        return true;
    }

    @Override
    public void viewAllUsers() {
        if (users.isEmpty()) { System.out.println("No registered users."); return; }
        for (LibraryUser u : users) u.displayDetails();   // polymorphic call
    }

    @Override
    public void searchUser(int userId) {
        LibraryUser u = findUser(userId);
        if (u == null) System.out.println("User not found!");
        else u.displayDetails();
    }

    @Override
    public boolean updateUser(int userId, String name, String email, String department) {
        LibraryUser u = findUser(userId);
        if (u == null) { System.out.println("User not found!"); return false; }
        if (!name.isBlank()) u.setName(name);
        if (!email.isBlank()) u.setEmail(email);
        if (!department.isBlank()) u.setDepartment(department);
        System.out.println("\nUser Updated Successfully!");
        return true;
    }

    @Override
    public boolean deleteUser(int userId) {
        LibraryUser u = findUser(userId);
        if (u == null) { System.out.println("User not found!"); return false; }
        if (activeLoans(userId) > 0) {
            System.out.println("Cannot delete: user still has borrowed books.");
            return false;
        }
        users.remove(u);
        System.out.println("\nUser Deleted Successfully!");
        return true;
    }

    // ---------- transactions ----------
    @Override
    public boolean issueBook(int userId, int bookId) {
        LibraryUser u = findUser(userId);
        if (u == null) { System.out.println("User is not registered!"); return false; }
        Book b = findBook(bookId);
        if (b == null) { System.out.println("Book not found!"); return false; }
        if (!b.isAvailable()) { System.out.println("Book is already issued to someone else!"); return false; }
        if (activeLoans(userId) >= u.getMaxBooks()) {
            System.out.println("Borrow limit reached (" + u.getMaxBooks() + " books for a " + u.getUserType() + ").");
            return false;
        }
        Transaction t = new Transaction(u, b);
        transactions.add(t);
        b.setAvailable(false);
        System.out.println("\nBook Issued Successfully!");
        System.out.println("Return deadline: " + t.getDueDate());
        return true;
    }

    @Override
    public boolean returnBook(int bookId) {
        Transaction t = findActiveTransaction(bookId);
        if (t == null) { System.out.println("This book is not currently issued!"); return false; }
        t.returnBook(LocalDate.now());
        System.out.println("\nBook Returned Successfully!");
        if (t.getFine() > 0) System.out.printf("Late return! Fine to pay: Rs.%.2f%n", t.getFine());
        return true;
    }

    /** Overload used for testing late returns. */
    public boolean returnBook(int bookId, LocalDate date) {
        Transaction t = findActiveTransaction(bookId);
        if (t == null) return false;
        t.returnBook(date);
        if (t.getFine() > 0) System.out.printf("Late return! Fine to pay: Rs.%.2f%n", t.getFine());
        return true;
    }

    @Override
    public void viewTransactions() {
        if (transactions.isEmpty()) { System.out.println("No transactions yet."); return; }
        for (Transaction t : transactions) t.displayDetails();
    }

    @Override
    public void viewPendingFines() {
        double total = 0;
        boolean any = false;
        LocalDate today = LocalDate.now();
        for (Transaction t : transactions) {
            double fine = t.getFine();
            if (!t.isReturned() && today.isAfter(t.getDueDate())) {   // overdue and still out
                long late = java.time.temporal.ChronoUnit.DAYS.between(t.getDueDate(), today);
                fine = late * t.getUser().getFinePerDay();
            }
            if (fine > 0) {
                any = true;
                total += fine;
                System.out.printf("User %d (%s) - Book %d (%s) - Fine: Rs.%.2f%n",
                        t.getUser().getUserId(), t.getUser().getName(),
                        t.getBook().getBookId(), t.getBook().getTitle(), fine);
            }
        }
        System.out.println(any ? String.format("Total pending fines: Rs.%.2f", total) : "No pending fines.");
    }
}
