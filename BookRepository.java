import java.util.List;

public interface BookRepository {
    void addBook(Book book);
    List<Book> getAllBook();
    Book findByTitle(String title);
    boolean removeById(int id);
}
