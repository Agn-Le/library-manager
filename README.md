# Terminalowy Menedżer Biblioteki

## Opis projektu

Aplikacja terminalowa do zarządzania biblioteką książek. Umożliwia przeglądanie, wyszukiwanie oraz zarządzanie katalogiem książek w zależności od roli użytkownika.

## Funkcjonalności

### Użytkownik (USER)
- Przeglądanie listy wszystkich książek
- Wyszukiwanie książek po tytule
- Wyszukiwanie książek po autorze

### Administrator (ADMIN)
- Wszystkie funkcje użytkownika
- Dodawanie nowych książek
- Edytowanie istniejących książek
- Usuwanie książek

## Technologie

- **Java 21**
- **Maven** - zarządzanie projektem i zależnościami
- **Spring Context** - wstrzykiwanie zależności (Dependency Injection)
- **Lombok** - automatyczne generowanie kodu (gettery, settery, konstruktory)

## Architektura projektu

```
pl.edu.wszib.library/
├── model/              # Modele danych (Book, User, Role)
├── database/           # Warstwa dostępu do danych (symulacja bazy)
├── authentication/     # Serwis autentykacji
├── gui/                # Interfejs użytkownika (terminal)
├── core/               # Główna logika aplikacji
├── configuration/      # Konfiguracja Spring
└── App.java            # Punkt startowy
```

## Uruchomienie

### Wymagania
- Java 21 lub nowsza
- Maven 3.6 lub nowszy

### Kompilacja i uruchomienie

```bash
# Przejdź do katalogu projektu
cd library-manager

# Kompilacja
mvn compile

# Uruchomienie
mvn exec:java -Dexec.mainClass="pl.edu.wszib.library.App"
```

Lub skompiluj do JAR:

```bash
mvn package
java -jar target/library-manager-1.0-SNAPSHOT.jar
```

## Konta testowe

| Login | Hasło     | Rola  |
|-------|-----------|-------|
| admin | admin123  | ADMIN |
| user  | user123   | USER  |

## Przykładowe użycie

```
========================================
   TERMINALOWY MENEDZER BIBLIOTEKI
========================================

(Wpisz 0 aby zakonczyc program)
Login: admin
Haslo: admin123

========================================
Witaj, admin!
Twoja rola: ADMIN
========================================

=== MENU ADMINISTRATORA ===
1. Wyswietl wszystkie ksiazki
2. Wyszukaj ksiazke
3. Dodaj nowa ksiazke
4. Edytuj ksiazke
5. Usun ksiazke
0. Wyloguj
Wybierz opcje: 1
```

## Struktura klas

### Model
- `Book` - reprezentuje książkę (id, title, author)
- `User` - reprezentuje użytkownika (login, password, role)
- `Role` - enum z rolami (USER, ADMIN)

### Database (interfejs + implementacja)
- `IBookRepository` / `BookRepository` - operacje CRUD na książkach
- `IUserRepository` / `UserRepository` - operacje na użytkownikach

### Authentication
- `IAuthenticator` / `Authenticator` - logowanie użytkowników

### GUI
- `IGUI` / `GUI` - interfejs terminalowy

### Core
- `ICore` / `Core` - główna logika aplikacji

## Autor

Projekt edukacyjny

## Licencja

MIT
