public class Faculty extends LibraryUser {
    private String department;

    public Faculty(int userId, String name, String email, String department) {
        super(userId, name, email);
        this.department = department;
    }

    @Override public int getMaxBooks() { return 10; }
    @Override public int getLoanDays() { return 30; }
    @Override public double getFinePerDay() { return 1.0; }
    @Override public String getUserType() { return "Faculty"; }
    @Override public String getDepartment() { return department; }
    @Override public void setDepartment(String department) { this.department = department; }

    @Override
    public void displayDetails() {
        System.out.printf("ID: %-6d | Faculty | Name: %-15s | Email: %-22s | Dept: %-12s | Limit: %d books, %d days%n",
                getUserId(), getName(), getEmail(), department, getMaxBooks(), getLoanDays());
    }
}
