package pl.edu.wszib.library.gui;

import pl.edu.wszib.library.model.Book;

import java.util.List;
public interface IGUI {

    // ============================================
    // METODY LOGOWANIA
    // ============================================

    String readLogin();
    String readPassword();
    void showLoginError();
    void showWelcomeMessage(String login, String role);

    // ============================================
    // MENU GŁÓWNE
    // ============================================

    String showUserMenuAndRead();
    String showAdminMenuAndRead();
    void showWrongOptionMessage();

    // ============================================
    // WYŚWIETLANIE KSIĄŻEK
    // ============================================

    void showBooks(List<Book> books);
    void showNoBooksFound();

    // ============================================
    // WYSZUKIWANIE
    // ============================================

    String showSearchMenuAndRead();
    String readSearchPhrase();

    // ============================================
    // OPERACJE ADMINA
    // ============================================

    Book readNewBookData();
    int readBookId();
    Book readUpdatedBookData(int id);
    void showBookAddedMessage();
    void showBookDeletedMessage();
    void showBookUpdatedMessage();
    void showBookNotFoundMessage();
    void showGoodbyeMessage();
}
