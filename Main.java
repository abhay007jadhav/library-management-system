import java.util.ArrayList;
import java.util.Scanner;

/**
 * Library Management System - a console project demonstrating
 * object-oriented programming in Java: classes, objects,
 * encapsulation and collections.
 */
class Book {
    private final int id;
    private final String title;
    private final String author;
    private boolean issued;
    private Member issuedTo;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
        this.issuedTo = null;
    }

    int getId() {
        return id;
    }

    String getTitle() {
        return title;
    }

    String getAuthor() {
        return author;
    }

    boolean isIssued() {
        return issued;
    }

    Member getIssuedTo() {
        return issuedTo;
    }

    void issueTo(Member member) {
        issued = true;
        issuedTo = member;
    }

    void markReturned() {
        issued = false;
        issuedTo = null;
    }

    @Override
    public String toString() {
        String status = issued
                ? "Issued to " + issuedTo.getName() + " (Member ID " + issuedTo.getId() + ")"
                : "Available";
        return id + ". \"" + title + "\" by " + author + " - " + status;
    }
}

class Member {
    private final int id;
    private final String name;
    private final ArrayList<Book> borrowedBooks;

    Member(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    void borrow(Book book) {
        borrowedBooks.add(book);
    }

    void giveBack(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return id + ". " + name + " (" + borrowedBooks.size() + " book(s) borrowed)";
    }
}

class Library {
    private final ArrayList<Book> books = new ArrayList<>();
    private final ArrayList<Member> members = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
    }

    void addMember(Member member) {
        members.add(member);
    }

    Book findBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    Member findMember(int id) {
        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    void listAvailableBooks() {
        System.out.println("\nAvailable books:");
        boolean found = false;
        for (Book book : books) {
            if (!book.isIssued()) {
                System.out.println("  " + book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No books are available right now.");
        }
    }

    void listAllBooks() {
        System.out.println("\nAll books:");
        for (Book book : books) {
            System.out.println("  " + book);
        }
    }

    void listMembers() {
        System.out.println("\nMembers:");
        for (Member member : members) {
            System.out.println("  " + member);
        }
    }

    void searchByTitle(String keyword) {
        System.out.println("\nSearch results for \"" + keyword + "\":");
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println("  " + book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No book found with that title.");
        }
    }

    void issueBook(int bookId, int memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);
        if (book == null) {
            System.out.println("Book ID " + bookId + " not found.");
            return;
        }
        if (member == null) {
            System.out.println("Member ID " + memberId + " not found.");
            return;
        }
        if (book.isIssued()) {
            System.out.println("\"" + book.getTitle() + "\" is already issued to "
                    + book.getIssuedTo().getName() + ".");
            return;
        }
        book.issueTo(member);
        member.borrow(book);
        System.out.println("Issued \"" + book.getTitle() + "\" to " + member.getName() + ".");
    }

    void returnBook(int bookId) {
        Book book = findBook(bookId);
        if (book == null) {
            System.out.println("Book ID " + bookId + " not found.");
            return;
        }
        if (!book.isIssued()) {
            System.out.println("\"" + book.getTitle() + "\" is not issued to anyone.");
            return;
        }
        Member member = book.getIssuedTo();
        member.giveBack(book);
        book.markReturned();
        System.out.println("Returned \"" + book.getTitle() + "\" from " + member.getName() + ".");
    }
}

public class Main {
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    public static void main(String[] args) {
        Library library = new Library();

        // Sample books and members so the program is ready to try.
        library.addBook(new Book(1, "Clean Code", "Robert C. Martin"));
        library.addBook(new Book(2, "Introduction to Algorithms", "Thomas H. Cormen"));
        library.addBook(new Book(3, "Head First Java", "Kathy Sierra"));
        library.addBook(new Book(4, "The Pragmatic Programmer", "David Thomas"));
        library.addBook(new Book(5, "Operating System Concepts", "Abraham Silberschatz"));

        library.addMember(new Member(101, "Aarav Patil"));
        library.addMember(new Member(102, "Sneha Deshmukh"));
        library.addMember(new Member(103, "Rohan Shinde"));

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. List available books");
            System.out.println("2. List all books");
            System.out.println("3. List members");
            System.out.println("4. Search book by title");
            System.out.println("5. Issue a book");
            System.out.println("6. Return a book");
            System.out.println("7. Add a book");
            System.out.println("8. Add a member");
            System.out.println("9. Exit");
            int choice = readInt(scanner, "Choose an option (1-9): ");

            switch (choice) {
                case 1:
                    library.listAvailableBooks();
                    break;
                case 2:
                    library.listAllBooks();
                    break;
                case 3:
                    library.listMembers();
                    break;
                case 4:
                    System.out.print("Enter part of the book title: ");
                    library.searchByTitle(scanner.nextLine().trim());
                    break;
                case 5: {
                    int bookId = readInt(scanner, "Book ID to issue: ");
                    int memberId = readInt(scanner, "Member ID: ");
                    library.issueBook(bookId, memberId);
                    break;
                }
                case 6: {
                    int bookId = readInt(scanner, "Book ID to return: ");
                    library.returnBook(bookId);
                    break;
                }
                case 7: {
                    int id = readInt(scanner, "New book ID: ");
                    if (library.findBook(id) != null) {
                        System.out.println("A book with this ID already exists.");
                        break;
                    }
                    System.out.print("Title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Author: ");
                    String author = scanner.nextLine().trim();
                    library.addBook(new Book(id, title, author));
                    System.out.println("Book added.");
                    break;
                }
                case 8: {
                    int id = readInt(scanner, "New member ID: ");
                    if (library.findMember(id) != null) {
                        System.out.println("A member with this ID already exists.");
                        break;
                    }
                    System.out.print("Member name: ");
                    String name = scanner.nextLine().trim();
                    library.addMember(new Member(id, name));
                    System.out.println("Member added.");
                    break;
                }
                case 9:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 9.");
            }
        }
        scanner.close();
    }
}
