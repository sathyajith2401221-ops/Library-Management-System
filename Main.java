
import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private int id;
    private String title;
    private String author;
    private boolean available;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowBook() {
        available = false;
    }

    public void returnBook() {
        available = true;
    }

    public void displayBook() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " +
                (available ? "Available" : "Borrowed"));
        System.out.println("-------------------------");
    }
}

abstract class User {
    protected int userId;
    protected String name;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    abstract void displayDetails();
}

class Member extends User {

    public Member(int userId, String name) {
        super(userId, name);
    }

    @Override
    void displayDetails() {
        System.out.println("Member ID: " + userId);
        System.out.println("Member Name: " + name);
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getId() == book.getId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found!");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }

    public void searchBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                book.displayBook();
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void borrowBook(int id, Member member) {
        for (Book book : books) {
            if (book.getId() == id) {
                if (book.isAvailable()) {
                    book.borrowBook();
                    System.out.println("Book borrowed successfully!");
                    member.displayDetails();
                } else {
                    System.out.println("Book is already borrowed!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void returnBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                if (!book.isAvailable()) {
                    book.returnBook();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book is already available!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice = 0;

        System.out.println("================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("================================");

        do {
            System.out.println("\n1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author Name: ");
                        String author = sc.nextLine();

                        library.addBook(new Book(id, title, author));
                        break;

                    case 2:
                        library.displayBooks();
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int searchId = Integer.parseInt(sc.nextLine());
                        library.searchBook(searchId);
                        break;

                    case 4:
                        System.out.print("Enter Book ID: ");
                        int borrowId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Member ID: ");
                        int memberId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Member Name: ");
                        String memberName = sc.nextLine();

                        Member member = new Member(memberId, memberName);
                        library.borrowBook(borrowId, member);
                        break;

                    case 5:
                        System.out.print("Enter Book ID: ");
                        int returnId = Integer.parseInt(sc.nextLine());
                        library.returnBook(returnId);
                        break;

                    case 6:
                        System.out.println("Thank you for visiting our library!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 6);

        sc.close();
    }
}
