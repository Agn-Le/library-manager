package pl.edu.wszib.library.authentication;

import lombok.RequiredArgsConstructor;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Component;
import pl.edu.wszib.library.model.User;
import pl.edu.wszib.library.database.IUserRepository;

/**
 * Authenticator - IMPLEMENTACJA interfejsu IAuthenticator.
 *
 * @Component - oznacza, że Spring ma zarządzać tą klasą
 * @RequiredArgsConstructor - Lombok generuje konstruktor dla pól final
 *
 * HASHOWANIE HASEŁ:
 * Używamy MD5 (Message Digest 5) do hashowania haseł.
 * Hash to jednokierunkowa funkcja - z hasła można obliczyć hash,
 * ale z hasha nie da się odzyskać hasła.
 *
 * Przykład:
 * "admin123" -> MD5 -> "0192023a7bbd73250516f069df18b500"
 *
 * Porównujemy hash wprowadzonego hasła z hashem zapisanym w bazie.
 */
@Component
@RequiredArgsConstructor
public class Authenticator implements IAuthenticator {

    // Wstrzykiwanie zależności - Spring wstrzykuje IUserRepository
    private final IUserRepository userRepository;

    // Przechowuje aktualnie zalogowanego użytkownika
    private User loggedUser = null;

    /**
     * Próbuje zalogować użytkownika.
     *
     * 1. Szukamy użytkownika po loginie
     * 2. Hashujemy wprowadzone hasło za pomocą MD5
     * 3. Porównujemy hash z hashem zapisanym w bazie
     *
     * @param login - login użytkownika
     * @param password - hasło wprowadzone przez użytkownika (niezahashowane)
     * @return true jeśli logowanie udane
     */
    @Override
    public boolean authenticate(String login, String password) {
        // 1. Szukamy użytkownika o podanym loginie
        User user = this.userRepository.findByLogin(login);

        // 2. Sprawdzamy czy użytkownik istnieje
        if (user == null) {
            return false;
        }

        // 3. Hashujemy wprowadzone hasło za pomocą MD5
        String hashedPassword = DigestUtils.md5Hex(password);

        // 4. Porównujemy hash z hasłem zapisanym w bazie
        if (user.getPassword().equals(hashedPassword)) {
            this.loggedUser = user;
            return true;
        }

        return false;
    }

    @Override
    public User getLoggedUser() {
        return this.loggedUser;
    }

    @Override
    public void logout() {
        this.loggedUser = null;
    }
}
