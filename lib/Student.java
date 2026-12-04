public class Student extends LibraryUser {
    private String department;

    public Student(int userId, String name, String email, String department) {
        super(userId, name, email);
        this.department = department;
    }

    @Override public int getMaxBooks() { return 3; }
    @Override public int getLoanDays() { return 14; }
    @Override public double getFinePerDay() { return 2.0; }
    @Override public String getUserType() { return "Student"; }
    @Override public String getDepartment() { return department; }
    @Override public void setDepartment(String department) { this.department = department; }

    @Override
    public void displayDetails() {
        System.out.printf("ID: %-6d | Student | Name: %-15s | Email: %-22s | Course: %-10s | Limit: %d books, %d days%n",
                getUserId(), getName(), getEmail(), department, getMaxBooks(), getLoanDays());
    }
}
