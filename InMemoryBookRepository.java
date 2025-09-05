import java.util.List;
import java.util.ArrayList;

public class InMemoryBookRepository implements BookRepository{

    private List<Book> books = new ArrayList<>();

    @Override
    public void addBook(Book book) {
        books.add(book);
    }

    @Override
    public List<Book> getAllBook() {
        return books;
    }

    @Override
    public Book findByTitle(String title) {
        for(Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;  // tìm thấy
            }
        }
        return null;
    }

    @Override
    public boolean removeById(int id) {
        return books.removeIf(book -> book.getId() == id);
    }
}