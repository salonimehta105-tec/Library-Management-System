
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        // Default books
        books.add(new Book(101, "Java", "James Gosling"));
        books.add(new Book(102, "Python", "Guido van Rossum"));
        books.add(new Book(103, "C Programming", "Dennis Ritchie"));

        while (true) {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Search Book");
            System.out.println("2. Add New Book");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                boolean found = false;

                for (Book b : books) {
                    if (b.bookId == id) {
                        b.displayBook();
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Book not found!");
                }

            } else if (choice == 2) {

                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                boolean exists = false;

                for (Book b : books) {
                    if (b.bookId == id) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println("Book ID already exists!");
                } else {

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, name, author));

                    System.out.println("Book added successfully!");
                }

            } else if (choice == 3) {

                System.out.println("Thank You!");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
