package pl.edu.wszib.library.database;

import org.springframework.stereotype.Component;
import pl.edu.wszib.library.model.Book;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookRepository implements IBookRepository {
    private final List<Book> books = new ArrayList<>();
    private int idCounter = 1;

    public BookRepository() {
        this.books.add(new Book(
                idCounter++,
                "Pan Tadeusz",
                "Adam Mickiewicz"
        ));

        this.books.add(new Book(
                idCounter++,
                "Lalka",
                "Boleslaw Prus"
        ));

        this.books.add(new Book(
                idCounter++,
                "Quo Vadis",
                "Henryk Sienkiewicz"
        ));

        this.books.add(new Book(
                idCounter++,
                "Potop",
                "Henryk Sienkiewicz"
        ));

        this.books.add(new Book(
                idCounter++,
                "Dziady",
                "Adam Mickiewicz"
        ));
    }

    @Override
    public List<Book> findAll() {
        return this.books;
    }

    @Override
    public Book findById(int id) {
        for (Book book : this.books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    @Override
    public List<Book> findByTitle(String title) {
        List<Book> result = new ArrayList<>();

        for (Book book : this.books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }

    @Override
    public List<Book> findByAuthor(String author) {
        List<Book> result = new ArrayList<>();

        for (Book book : this.books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }

    @Override
    public void add(Book book) {
        this.books.add(book);
    }

    @Override
    public boolean update(Book book) {
        for (int i = 0; i < this.books.size(); i++) {
            if (this.books.get(i).getId() == book.getId()) {
                this.books.set(i, book);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        for (int i = 0; i < this.books.size(); i++) {
            if (this.books.get(i).getId() == id) {
                this.books.remove(i);
                return true;
            }
        }

        return false;
    }

    @Override
    public int getNextId() {
        return this.idCounter++;
    }
}
