public class Main {
    public static void main(String[] args) {
        BookRepository repo = new InMemoryBookRepository();
        BookService service = new BookService(repo);
        ConsoleUI ui = new ConsoleUI(service);
        ui.run();
    }
}
