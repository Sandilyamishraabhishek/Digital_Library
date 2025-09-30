import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean isAvailable = true;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }
}

class User {
    int id;
    String name;
    List<Book> borrowedBooks = new ArrayList<>();

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Admin {
    String username;
    String password;

    Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

public class DigitalLibrary {
    static Scanner sc = new Scanner(System.in);
    static List<Book> books = new ArrayList<>();
    static List<User> users = new ArrayList<>();
    static Admin admin = new Admin("admin", "admin123");

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== DIGITAL LIBRARY MANAGEMENT =====");
            System.out.println("1. Admin Login");
            System.out.println("2. User Panel");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    adminLogin();
                    break;
                case 2:
                    userPanel();
                    break;
                case 3:
                    exit = true;
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ----------------- ADMIN MODULE -----------------
    static void adminLogin() {
        System.out.print("Enter username: ");
        String uname = sc.next();
        System.out.print("Enter password: ");
        String pass = sc.next();

        if (uname.equals(admin.username) && pass.equals(admin.password)) {
            System.out.println("Admin Login Successful!");
            adminMenu();
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    static void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. View All Books");
            System.out.println("4. Back");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addBook(); break;
                case 2: removeBook(); break;
                case 3: viewBooks(); break;
                case 4: back = true; break;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        int id = sc.nextInt();
        books.removeIf(b -> b.id == id);
        System.out.println("Book removed (if existed).");
    }

    static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book b : books) {
                System.out.println("ID: " + b.id + " | " + b.title + " by " + b.author + 
                                   " | Available: " + b.isAvailable);
            }
        }
    }

    // ----------------- USER MODULE -----------------
    static void userPanel() {
        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        User user = users.stream().filter(u -> u.id == id).findFirst().orElse(null);
        if (user == null) {
            user = new User(id, name);
            users.add(user);
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- USER MENU ---");
            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Borrowed Books");
            System.out.println("5. Back");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: viewBooks(); break;
                case 2: borrowBook(user); break;
                case 3: returnBook(user); break;
                case 4: viewBorrowedBooks(user); break;
                case 5: back = true; break;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void borrowBook(User user) {
        System.out.print("Enter Book ID to borrow: ");
        int id = sc.nextInt();
        for (Book b : books) {
            if (b.id == id && b.isAvailable) {
                b.isAvailable = false;
                user.borrowedBooks.add(b);
                System.out.println("Book borrowed successfully!");
                return;
            }
        }
        System.out.println("Book not available.");
    }

    static void returnBook(User user) {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        Book bookToReturn = null;
        for (Book b : user.borrowedBooks) {
            if (b.id == id) {
                bookToReturn = b;
                break;
            }
        }
        if (bookToReturn != null) {
            bookToReturn.isAvailable = true;
            user.borrowedBooks.remove(bookToReturn);
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("You haven't borrowed this book.");
        }
    }

    static void viewBorrowedBooks(User user) {
        if (user.borrowedBooks.isEmpty()) {
            System.out.println("No borrowed books.");
        } else {
            for (Book b : user.borrowedBooks) {
                System.out.println("ID: " + b.id + " | " + b.title + " by " + b.author);
            }
        }
    }
}