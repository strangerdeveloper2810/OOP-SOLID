import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner = new Scanner(System.in);
    private final BookService bookService;

    public ConsoleUI(BookService bookService) {
        this.bookService = bookService;
    }

    public void run() {
        while (true) {
            showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addBookUI();
                case "2" -> showAllBooks();
                case "3" -> searchBook();
                case "4" -> deleteBook();
                case "0" -> {
                    System.out.println("Exiting program...");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n==== Library Management ====");
        System.out.println("1. Add new book");
        System.out.println("2. Show all books");
        System.out.println("3. Search book by title");
        System.out.println("4. Delete book by ID");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    private void addBookUI() {
        System.out.print("Enter book ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        Book book = new Book(id, title, author);
        bookService.addBook(book);

        System.out.println("✅ Book added successfully!");
    }

    private void showAllBooks() {
        List<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }

        System.out.println("\n--- Book List ---");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private void searchBook() {
        System.out.print("Enter book title to search: ");
        String title = scanner.nextLine();

        Book found = bookService.searchByTitle(title);
        if (found != null) {
            System.out.println("✅ Found: " + found);
        } else {
            System.out.println("❌ Book not found.");
        }
    }

    private void deleteBook() {
        System.out.print("Enter book ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        boolean removed = bookService.deleteById(id);
        if (removed) {
            System.out.println("✅ Book removed successfully.");
        } else {
            System.out.println("❌ Book not found.");
        }
    }


}
