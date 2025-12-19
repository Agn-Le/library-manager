package pl.edu.wszib.library.gui;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pl.edu.wszib.library.model.Book;

import java.util.List;
import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class GUI implements IGUI {

    private final Scanner scanner;

    // ============================================
    // METODY LOGOWANIA
    // ============================================

    @Override
    public String readLogin() {
        System.out.print("Nazwa użytkownika (lub 0 aby wyjść): ");
        return this.scanner.nextLine();
    }

    @Override
    public String readPassword() {
        System.out.print("Haslo: ");
        return this.scanner.nextLine();
    }

    @Override
    public void showLoginError() {
        System.out.println("\n=== BLAD LOGOWANIA ===");
        System.out.println("Nieprawidlowy login lub haslo!");
        System.out.println("Sprobuj ponownie.\n");
    }

    @Override
    public void showWelcomeMessage(String login, String role) {
        System.out.println("\n========================================");
        System.out.println("Witaj, " + login + "!");
        System.out.println("Twoja rola: " + role);
        System.out.println("========================================\n");
    }

    // ============================================
    // MENU GŁÓWNE
    // ============================================

    @Override
    public String showUserMenuAndRead() {
        System.out.println("\n=== MENU UZYTKOWNIKA ===");
        System.out.println("1. Wyswietl wszystkie ksiazki");
        System.out.println("2. Wyszukaj ksiazke");
        System.out.println("0. Wyloguj");
        System.out.print("Wybierz opcje: ");

        return this.scanner.nextLine();
    }

    @Override
    public String showAdminMenuAndRead() {
        System.out.println("\n=== MENU ADMINISTRATORA ===");
        System.out.println("1. Wyswietl wszystkie ksiazki");
        System.out.println("2. Wyszukaj ksiazke");
        System.out.println("3. Dodaj nowa ksiazke");
        System.out.println("4. Edytuj ksiazke");
        System.out.println("5. Usun ksiazke");
        System.out.println("0. Wyloguj");
        System.out.print("Wybierz opcje: ");

        return this.scanner.nextLine();
    }

    @Override
    public void showWrongOptionMessage() {
        System.out.println("\n!!! Nieprawidlowa opcja. Sprobuj ponownie. !!!\n");
    }

    // ============================================
    // WYŚWIETLANIE KSIĄŻEK
    // ============================================

    @Override
    public void showBooks(List<Book> books) {
        System.out.println("\n========== LISTA KSIAZEK ==========");
        System.out.println("-----------------------------------");
        for (Book book : books) {
            System.out.println("ID:     " + book.getId());
            System.out.println("Tytul:  " + book.getTitle());
            System.out.println("Autor:  " + book.getAuthor());
            System.out.println("-----------------------------------");
        }
    }

    @Override
    public void showNoBooksFound() {
        System.out.println("\n--- Nie znaleziono zadnych ksiazek ---\n");
    }

    // ============================================
    // WYSZUKIWANIE
    // ============================================

    @Override
    public String showSearchMenuAndRead() {
        System.out.println("\n=== WYSZUKIWANIE ===");
        System.out.println("1. Szukaj po tytule");
        System.out.println("2. Szukaj po autorze");
        System.out.println("0. Powrot");
        System.out.print("Wybierz opcje: ");

        return this.scanner.nextLine();
    }

    @Override
    public String readSearchPhrase() {
        System.out.print("Wpisz fraze do wyszukania: ");
        return this.scanner.nextLine();
    }

    // ============================================
    // OPERACJE ADMINA
    // ============================================

    @Override
    public Book readNewBookData() {
        System.out.println("\n=== DODAWANIE NOWEJ KSIAZKI ===");

        System.out.print("Tytul: ");
        String title = this.scanner.nextLine();

        System.out.print("Autor: ");
        String author = this.scanner.nextLine();

        return new Book(0, title, author);
    }

    @Override
    public int readBookId() {
        System.out.print("Podaj ID ksiazki: ");
        return Integer.parseInt(this.scanner.nextLine());
    }

    @Override
    public Book readUpdatedBookData(int id) {
        System.out.println("\n=== EDYCJA KSIAZKI (ID: " + id + ") ===");

        System.out.print("Nowy tytul: ");
        String title = this.scanner.nextLine();

        System.out.print("Nowy autor: ");
        String author = this.scanner.nextLine();

        return new Book(id, title, author);
    }

    @Override
    public void showBookAddedMessage() {
        System.out.println("\n+++ Ksiazka zostala dodana! +++\n");
    }

    @Override
    public void showBookDeletedMessage() {
        System.out.println("\n--- Ksiazka zostala usunieta ---\n");
    }

    @Override
    public void showBookUpdatedMessage() {
        System.out.println("\n*** Ksiazka zostala zaktualizowana ***\n");
    }

    @Override
    public void showBookNotFoundMessage() {
        System.out.println("\n!!! Nie znaleziono ksiazki o podanym ID !!!\n");
    }

    @Override
    public void showGoodbyeMessage() {
        System.out.println("\n========================================");
        System.out.println("Dziekujemy za korzystanie z Menadżera Biblioteki.");
        System.out.println("========================================\n");
    }
}
