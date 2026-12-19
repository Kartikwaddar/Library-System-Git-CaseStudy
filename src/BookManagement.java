
import java.util.ArrayList;
import java.util.Scanner;

public class BookManagement {

    static ArrayList<Book> books = new ArrayList<>();

    static class Book {
        int bookId;
        String title;
        String author;
        boolean available;

        Book(int bookId, String title, String author) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.available = true;
        }
    }

    public static void addBook(Scanner sc) {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findBook(id) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));

        System.out.println("Book added successfully!");
    }

    public static void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n--- BOOK DETAILS ---");

        for (Book book : books) {
            System.out.println("Book ID: " + book.bookId);
            System.out.println("Title: " + book.title);
            System.out.println("Author: " + book.author);
            System.out.println("Available: " +
                    (book.available ? "Yes" : "No"));
            System.out.println("----------------------");
        }
    }

    public static Book findBook(int id) {

        for (Book book : books) {
            if (book.bookId == id) {
                return book;
            }
        }

        return null;
    }

    public static void searchBook(Scanner sc) {

        System.out.print("Enter Book ID to search: ");
        int id = sc.nextInt();

        Book book = findBook(id);

        if (book != null) {
            System.out.println("Book Found!");
            System.out.println("Title: " + book.title);
            System.out.println("Author: " + book.author);
        } else {
            System.out.println("Book not found!");
        }
    }
}
