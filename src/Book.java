

public class Book {

    int bookId;
    String bookName;
    String author;
    boolean isAvailable;

    // Constructor
    public Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.isAvailable = true;
    }

    // Display book details
    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable);
        System.out.println("-------------------------");
    }
}
