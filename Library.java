import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

/**
 * Represents a book in the Library Management System.
 *
 * Each book has an ID, name, author, issue status,
 * student information, and issue date.
 *
 * @author Ronak
 * @version 0.01
 * @since 2026
 */
class Book {

    private int id;
    private String name;
    private String author;
    private String issuedTo;
    private Date issuedOn;

    /**
     * Creates a new book.
     *
     * @param id Unique book ID
     * @param name Name of the book
     * @param author Author of the book
     */
    public Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.issuedTo = null;
        this.issuedOn = null;
    }

    /**
     * Returns the book ID.
     *
     * @return Book ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the book name.
     *
     * @return Book name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the student's name who issued the book.
     *
     * @return Student name
     */
    public String getIssuedTo() {
        return issuedTo;
    }

    /**
     * Issues the book to a student.
     *
     * @param studentName Name of the student
     */
    public void issue(String studentName) {
        this.issuedTo = studentName;
        this.issuedOn = new Date();
    }

    /**
     * Marks the book as returned.
     */
    public void resetReturn() {
        this.issuedTo = null;
        this.issuedOn = null;
    }

    /**
     * Returns the details of the book.
     *
     * @return Book details as a String
     */
    @Override
    public String toString() {
        String info = "Book Number: " + id +
                "\nBook Name: " + name +
                "\nAuthor: " + author;

        if (issuedTo != null) {
            info += "\nIssued To: " + issuedTo +
                    "\nIssued On: " + issuedOn;
        }

        return info + "\n";
    }
}

/**
 * Manages all library operations.
 *
 * This class allows the user to:
 * <ul>
 * <li>Add books</li>
 * <li>Issue books</li>
 * <li>Return books</li>
 * <li>Display available books</li>
 * </ul>
 *
 * @author Ronak
 * @version 0.01
 * @since 2026
 */
class MyLibrary {

    /**
     * It contains all books that available in library.
    */
    public ArrayList<Book> books = new ArrayList<>();

    /**
     * It contains books that had been issued.
    */
    public ArrayList<Book> issuedBooks = new ArrayList<>();

    /**
     * Built-in class for take user input.
     */
    Scanner sc = new Scanner(System.in);

    /**
     * Provide index number to books.
     */
    int i = 1;

    /**
     * Displays all available books.
     */
    public void showAvailableBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        System.out.println("Available Books:");

        for (Book b : books) {
            System.out.println(b);
        }
    }

    /**
     * Adds a new book to the library.
     */
    public void addBook() {

        System.out.print("Enter Book Name: ");
        String bookName = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        Book newBook = new Book(i, bookName, author);

        books.add(newBook);

        System.out.println(bookName + " added successfully.");

        i++;
    }

    /**
     * Issues a book to a student.
     */
    public void issueBook() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        showAvailableBooks();

        System.out.print("Enter Book Number: ");

        int id = sc.nextInt();
        sc.nextLine();

        Book selectedBook = null;

        for (Book b : books) {
            if (b.getId() == id) {
                selectedBook = b;
                break;
            }
        }

        if (selectedBook != null) {

            System.out.print("Enter Student Name: ");

            String student = sc.nextLine();

            selectedBook.issue(student);

            issuedBooks.add(selectedBook);

            books.remove(selectedBook);

            System.out.println("Book Issued Successfully.");

        } else {

            System.out.println("Book not found.");
        }
    }

    /**
     * Returns an issued book.
     */
    public void returnBook() {

        if (issuedBooks.isEmpty()) {
            System.out.println("No issued books.");
            return;
        }

        System.out.println("Issued Books:");

        for (Book b : issuedBooks) {
            System.out.println(b);
        }

        System.out.print("Enter Book Number: ");

        int id = sc.nextInt();
        sc.nextLine();

        Book selectedBook = null;

        for (Book b : issuedBooks) {

            if (b.getId() == id) {

                selectedBook = b;
                break;
            }
        }

        if (selectedBook != null) {

            selectedBook.resetReturn();

            books.add(selectedBook);

            issuedBooks.remove(selectedBook);

            System.out.println("Book Returned Successfully.");

        } else {

            System.out.println("Invalid Book Number.");
        }
    }
}

/**
 * Library Management System
 *
 * This application allows the user to:
 * <ul>
 * <li>Add new books</li>
 * <li>Display available books</li>
 * <li>Issue books</li>
 * <li>Return books</li>
 * </ul>
 *
 * @author Ronak
 * @version 1.0
 * @since 2026
 * @see <a href="https://docs.oracle.com/en/java/javase/26/docs/api/index.html">Java Documentation</a>
 */
public class Library {

    /**
     * Creates a Library object.
     */
    public Library() {

    }

    /**
     * Starts the Library Management System.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MyLibrary library = new MyLibrary();

        boolean running = true;

        while (running) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");

            System.out.println("1. Show Available Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Add Book");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.showAvailableBooks();
                    break;

                case 2:
                    library.issueBook();
                    break;

                case 3:
                    library.returnBook();
                    break;

                case 4:
                    sc.nextLine();
                    library.addBook();
                    break;

                case 5:
                    running = false;
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }

        sc.close();
    }
}