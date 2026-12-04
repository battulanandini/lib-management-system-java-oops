public interface LibraryOperations {
    // Books
    boolean addBook(Book book);
    void viewAllBooks();
    void searchBook(String keyword);
    boolean updateBook(int bookId, String newTitle, String newAuthor);
    boolean deleteBook(int bookId);

    // Users
    boolean registerUser(LibraryUser user);
    void viewAllUsers();
    void searchUser(int userId);
    boolean updateUser(int userId, String name, String email, String department);
    boolean deleteUser(int userId);

    // Transactions
    boolean issueBook(int userId, int bookId);
    boolean returnBook(int bookId);
    void viewTransactions();
    void viewPendingFines();
}
