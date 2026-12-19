
import java.util.ArrayList;
import java.util.Scanner;

public class IssueManagement {

    static ArrayList<String> issuedBooks = new ArrayList<>();

    public static void issueBook(Scanner sc) {

        System.out.print("Enter Student Name: ");
        String student = sc.nextLine();

        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();
        sc.nextLine();

        BookManagement.Book book = BookManagement.findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.available) {
            System.out.println("Book is already issued!");
            return;
        }

        book.available = false;

        String record = "Student: " + student +
                ", Book ID: " + bookId;

        issuedBooks.add(record);

        System.out.println("Book issued successfully!");
    }

    public static void displayIssuedBooks() {

        System.out.println("\n--- ISSUED BOOKS ---");

        if (issuedBooks.isEmpty()) {
            System.out.println("No books have been issued.");
            return;
        }

        for (String record : issuedBooks) {
            System.out.println(record);
        }
    }
}
