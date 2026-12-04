public abstract class LibraryUser {
    private int userId;
    private String name;
    private String email;

    public LibraryUser(int userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    // Borrowing rules differ by user type (polymorphism)
    public abstract int getMaxBooks();
    public abstract int getLoanDays();
    public abstract double getFinePerDay();
    public abstract String getUserType();
    public abstract String getDepartment();
    public abstract void setDepartment(String department);

    public abstract void displayDetails();
}
