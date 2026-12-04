// Feature branch update - Library Management System
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try { return Integer.parseInt(readLine(prompt)); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid number."); }
        }
    }

    private static void printMenu() {
        System.out.println("Welcome to Library Management System - Branch 1 and Branch 2");
        System.out.println("1. Add Book Details");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Update Book");
        System.out.println("5. Delete Book\n");
        System.out.println("6. Register User");
        System.out.println("7. View All Users");
        System.out.println("8. Search User\n");
        System.out.println("9. Issue Book");
        System.out.println("10. Return Book");
        System.out.println("11. View Transactions\n");
        System.out.println("12. Exit\n");
        System.out.println("--- Extra options ---");
        System.out.println("13. Update User");
        System.out.println("14. Delete User");
        System.out.println("15. View Pending Fines\n");
    }

    public static void main(String[] args) {
        LibraryOperations library = new Library();

        while (true) {
            printMenu();
            int choice = readInt("Enter Your Choice: ");
            System.out.println();

            switch (choice) {
                case 1: {
                    int id = readInt("Enter Book ID: ");
                    String title = readLine("Enter Book Title: ");
                    String author = readLine("Enter Author Name: ");
                    library.addBook(new Book(id, title, author));
                    break;
                }
                case 2: library.viewAllBooks(); break;
                case 3: library.searchBook(readLine("Enter Book ID or Title: ")); break;
                case 4: {
                    int id = readInt("Enter Book ID: ");
                    String title = readLine("New Title (blank = keep): ");
                    String author = readLine("New Author (blank = keep): ");
                    library.updateBook(id, title, author);
                    break;
                }
                case 5: library.deleteBook(readInt("Enter Book ID: ")); break;
                case 6: {
                    String type = readLine("User type (S = Student, F = Faculty): ").toUpperCase();
                    if (!type.equals("S") && !type.equals("F")) { System.out.println("Invalid type!"); break; }
                    int id = readInt("Enter User ID: ");
                    String name = readLine("Enter Name: ");
                    String email = readLine("Enter Email: ");
                    String dept = readLine(type.equals("S") ? "Enter Course: " : "Enter Department: ");
                    LibraryUser user = type.equals("S")
                            ? new Student(id, name, email, dept)
                            : new Faculty(id, name, email, dept);
                    library.registerUser(user);
                    break;
                }
                case 7: library.viewAllUsers(); break;
                case 8: library.searchUser(readInt("Enter User ID: ")); break;
                case 9: {
                    int uid = readInt("Enter User ID: ");
                    int bid = readInt("Enter Book ID: ");
                    library.issueBook(uid, bid);
                    break;
                }
                case 10: library.returnBook(readInt("Enter Book ID: ")); break;
                case 11: library.viewTransactions(); break;
                case 12:
                    System.out.println("Thank you for using the Library Management System. Goodbye!");
                    return;
                case 13: {
                    int id = readInt("Enter User ID: ");
                    String name = readLine("New Name (blank = keep): ");
                    String email = readLine("New Email (blank = keep): ");
                    String dept = readLine("New Course/Department (blank = keep): ");
                    library.updateUser(id, name, email, dept);
                    break;
                }
                case 14: library.deleteUser(readInt("Enter User ID: ")); break;
                case 15: library.viewPendingFines(); break;
                default: System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
