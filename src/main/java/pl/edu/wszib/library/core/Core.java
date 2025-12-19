package pl.edu.wszib.library.core;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pl.edu.wszib.library.authentication.IAuthenticator;
import pl.edu.wszib.library.gui.IGUI;
import pl.edu.wszib.library.model.Book;
import pl.edu.wszib.library.model.Role;
import pl.edu.wszib.library.model.User;
import pl.edu.wszib.library.database.IBookRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class Core implements ICore {

    private final IGUI gui;
    private final IBookRepository bookRepository;
    private final IAuthenticator authenticator;

    @Override
    public void run() {
        boolean running = true;

        while (running) {

            // ========================================
            // LOGOWANIE
            // ========================================

            boolean isAuthenticated = false;

            while (!isAuthenticated) {
                String login = gui.readLogin();

                if (login.equals("0")) {
                    gui.showGoodbyeMessage();
                    return;
                }

                String password = gui.readPassword();

                isAuthenticated = authenticator.authenticate(login, password);

                if (!isAuthenticated) {
                    gui.showLoginError();
                }
            }

            User loggedUser = authenticator.getLoggedUser();
            gui.showWelcomeMessage(loggedUser.getLogin(), loggedUser.getRole().toString());

            // ========================================
            // MENU GŁÓWNE
            // ========================================

            boolean loggedIn = true;

            while (loggedIn) {
                if (loggedUser.getRole() == Role.ADMIN) {
                    loggedIn = handleAdminMenu();
                } else {
                    loggedIn = handleUserMenu();
                }
            }

            authenticator.logout();
            gui.showGoodbyeMessage();

            running = false;
        }
    }

    private boolean handleUserMenu() {
        String choice = gui.showUserMenuAndRead();

        switch (choice) {
            case "1":
                showAllBooks();
                return true;

            case "2":
                handleSearch();
                return true;

            case "0":
                return false;

            default:
                gui.showWrongOptionMessage();
                return true;
        }
    }

    private boolean handleAdminMenu() {
        String choice = gui.showAdminMenuAndRead();

        switch (choice) {
            case "1":
                showAllBooks();
                return true;

            case "2":
                handleSearch();
                return true;

            case "3":
                handleAddBook();
                return true;

            case "4":
                handleEditBook();
                return true;

            case "5":
                handleDeleteBook();
                return true;

            case "0":
                return false;

            default:
                gui.showWrongOptionMessage();
                return true;
        }
    }

    private void showAllBooks() {
        List<Book> books = bookRepository.findAll();

        if (books.isEmpty()) {
            gui.showNoBooksFound();
        } else {
            gui.showBooks(books);
        }
    }

    private void handleSearch() {
        String searchChoice = gui.showSearchMenuAndRead();

        switch (searchChoice) {
            case "1":
                String titlePhrase = gui.readSearchPhrase();
                List<Book> booksByTitle = bookRepository.findByTitle(titlePhrase);

                if (booksByTitle.isEmpty()) {
                    gui.showNoBooksFound();
                } else {
                    gui.showBooks(booksByTitle);
                }
                break;

            case "2":
                String authorPhrase = gui.readSearchPhrase();
                List<Book> booksByAuthor = bookRepository.findByAuthor(authorPhrase);

                if (booksByAuthor.isEmpty()) {
                    gui.showNoBooksFound();
                } else {
                    gui.showBooks(booksByAuthor);
                }
                break;

            case "0":
                break;

            default:
                gui.showWrongOptionMessage();
        }
    }

    private void handleAddBook() {
        Book newBook = gui.readNewBookData();

        int newId = bookRepository.getNextId();

        Book bookToAdd = new Book(
                newId,
                newBook.getTitle(),
                newBook.getAuthor()
        );

        bookRepository.add(bookToAdd);

        gui.showBookAddedMessage();
    }

    private void handleEditBook() {
        showAllBooks();

        int bookId = gui.readBookId();

        Book existingBook = bookRepository.findById(bookId);
        if (existingBook == null) {
            gui.showBookNotFoundMessage();
            return;
        }

        Book updatedBook = gui.readUpdatedBookData(bookId);

        boolean success = bookRepository.update(updatedBook);

        if (success) {
            gui.showBookUpdatedMessage();
        } else {
            gui.showBookNotFoundMessage();
        }
    }

    private void handleDeleteBook() {
        showAllBooks();
        int bookId = gui.readBookId();
        boolean success = bookRepository.delete(bookId);

        if (success) {
            gui.showBookDeletedMessage();
        } else {
            gui.showBookNotFoundMessage();
        }
    }
}
