import java.util.Scanner;

public class MyOnlineLibrary {
    static String[] books = {"Geeta", "Ramayana", "Mahabharat", "Gitanjali", "Godan", "E.G.O"};
    static String[] issuedBooks = new String[books.length];
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. View Available Books");
            System.out.println("2. Issue a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. View Issued Books");
            System.out.println("5. Close Library");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    viewAvailableBooks();
                    break;
                case 2:
                    issueBook(input);
                    break;
                case 3:
                    returnBook(input);
                    break;
                case 4:
                    viewIssuedBooks();
                    break;
                case 5:
                    System.out.println("Library Closed!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    static void viewAvailableBooks() {
        System.out.println("\nAvailable Books:");
        int i = 0;
        while (i < books.length) {
            System.out.println(i+"."+books[i]);
            i++;
        }
    }

    static void issueBook(Scanner input) {
        System.out.print("\nEnter the book name you want to issue: ");
        String bookName = input.next();


        for (int i = 0; i < books.length; i++) {
            if (books[i] != null && books[i].equals(bookName)) {

                // Look for the first empty spot in issuedBooks
                for (int j = 0; j < issuedBooks.length; j++) {
                    if (issuedBooks[j] == null) {
                        issuedBooks[j] = books[i];  // Issue the book
                        books[i] = null;  // Remove the book from available books
                        System.out.println("Book '" + bookName + "' issued successfully.");
                        return;
                    }
                }
            }
        }

        // If we reach here, it means the book was not found
        System.out.println("Book '" + bookName + "' is not available.");
    }


    // Return a book
    static void returnBook(Scanner input) {
        System.out.print("\nEnter the book name you want to return: ");
        String bookName = input.next();
        boolean bookReturned = false;

        // Look for the book in issuedBooks array and return it
        for (int i = 0; i < issuedBooks.length; i++) {
            if (issuedBooks[i] != null && issuedBooks[i].equals(bookName)) {
                // Find an empty spot in availableBooks array
                for (int j = 0; j < books.length; j++) {
                    if (books[j] == null) {
                        books[j] = bookName;  // Add it back to available books
                        issuedBooks[i] = null;  // Remove from issued books
                        System.out.println("Book '" + bookName + "' returned successfully.");
                        bookReturned = true;
                        break;
                    }
                }
                break;
            }
        }

        if (!bookReturned) {
            System.out.println("Book '" + bookName + "' was not issued from this library.");
        }
    }

    // View issued books
    static void viewIssuedBooks() {
        System.out.println("\nIssued Books:");
        boolean anyIssued = false;
        for (String issuedBook : issuedBooks) {
            if (issuedBook != null) {
                System.out.println(issuedBook);
                anyIssued = true;
            }
        }
        if (!anyIssued) {
            System.out.println("No books have been issued yet.");
        }
    }
}
