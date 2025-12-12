import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean isBorrowed;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    @Override
    public String toString() {
        return title + " by " + author + (isBorrowed ? " (Borrowed)" : "");
    }
}

public class LibraryApp {
    ArrayList<Book> books = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new LibraryApp().run();
    }

    public void run() {
        System.out.println("Welcome to Library App!");

        while (true) {
            showMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> printBooks();
                case 2 -> addBook();
                case 3 -> searchByTitle();
                case 4 -> borrowBook();
                case 5 -> returnBook();
                case 6 -> deleteBook();
                case 7 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Show all books");
        System.out.println("2. Add a book");
        System.out.println("3. Search by title");
        System.out.println("4. Borrow a book");
        System.out.println("5. Return a book");
        System.out.println("6. Delete a book");
        System.out.println("7. Exit");
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    private void printBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        System.out.println("Books in library:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    private void addBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        books.add(new Book(title, author));
        System.out.println("Book added successfully!");
    }

    private void searchByTitle() {
        System.out.print("Enter title to search: ");
        String query = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (Book book : books) {
            if (book.title.toLowerCase().contains(query)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("No books found with that title.");
    }

    private void borrowBook() {
        printBooks();
        if (books.isEmpty()) return;
        int index = readInt("Enter book number to borrow: ") - 1;
        if (index < 0 || index >= books.size()) {
            System.out.println("Invalid book number.");
            return;
        }
        Book book = books.get(index);
        if (book.isBorrowed) {
            System.out.println("This book is already borrowed.");
        } else {
            book.isBorrowed = true;
            System.out.println("You borrowed: " + book.title);
        }
    }

    private void returnBook() {
        printBooks();
        if (books.isEmpty()) return;
        int index = readInt("Enter book number to return: ") - 1;
        if (index < 0 || index >= books.size()) {
            System.out.println("Invalid book number.");
            return;
        }
        Book book = books.get(index);
        if (!book.isBorrowed) {
            System.out.println("This book was not borrowed.");
        } else {
            book.isBorrowed = false;
            System.out.println("You returned: " + book.title);
        }
    }

    private void deleteBook() {
        printBooks();
        if (books.isEmpty()) return;
        int index = readInt("Enter book number to delete: ") - 1;
        if (index < 0 || index >= books.size()) {
            System.out.println("Invalid book number.");
            return;
        }
        Book book = books.remove(index);
        System.out.println("Deleted: " + book.title);
    }
}

