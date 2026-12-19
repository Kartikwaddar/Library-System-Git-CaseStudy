
import java.util.Scanner;

public class ReturnManagement {

    public static void returnBook(Scanner sc) {

        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();

        BookManagement.Book book =
                BookManagement.findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.available) {
            System.out.println("This book is not issued!");
            return;
        }

        String record = null;

        for (String issued : IssueManagement.issuedBooks) {
            if (issued.contains("Book ID: " + bookId)) {
                record = issued;
                break;
            }
        }

        if (record == null) {
            System.out.println("Issue record not found!");
            return;
        }

        System.out.print("Enter late days (0 if on time): ");
        int lateDays = sc.nextInt();

        if (lateDays < 0) {
            System.out.println("Invalid number of days!");
            return;
        }

        int fine = lateDays * 5;

        book.available = true;
        IssueManagement.issuedBooks.remove(record);

        System.out.println("Book returned successfully!");
        System.out.println("Late Days: " + lateDays);
        System.out.println("Fine Amount: Rs. " + fine);
    }
}
