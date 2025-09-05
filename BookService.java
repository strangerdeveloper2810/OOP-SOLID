import java.util.List;

public class BookService {
    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {
        bookRepository.addBook(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.getAllBook();
    }

    public Book searchByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    public boolean deleteById(int id) {
        return bookRepository.removeById(id);
    }
}
