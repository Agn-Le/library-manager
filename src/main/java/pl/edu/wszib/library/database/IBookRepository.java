package pl.edu.wszib.library.database;

import pl.edu.wszib.library.model.Book;

import java.util.List;

public interface IBookRepository {
    List<Book> findAll();
    Book findById(int id);

    List<Book> findByTitle(String title);
    List<Book> findByAuthor(String author);

    void add(Book book);
    boolean update(Book book);
    boolean delete(int id);
    int getNextId();
}
