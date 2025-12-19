package pl.edu.wszib.library.database;

import org.springframework.stereotype.Component;
import pl.edu.wszib.library.model.Role;
import pl.edu.wszib.library.model.User;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserRepository implements IUserRepository {

    private final List<User> users = new ArrayList<>();

    /**
     * Konstruktor - inicjalizuje przykładowych użytkowników.
     *
     * HASŁA SĄ ZAHASHOWANE (MD5):
     * - "admin123" -> "0192023a7bbd73250516f069df18b500"
     * - "user123"  -> "6ad14ba9986e3615423dfca256d04e3f"
     *
     * Nigdy nie przechowujemy haseł w postaci jawnej!
     */
    public UserRepository() {
        this.users.add(new User(
                "admin",
                "0192023a7bbd73250516f069df18b500",  // MD5 z "admin123"
                Role.ADMIN
        ));
        this.users.add(new User(
                "user",
                "6ad14ba9986e3615423dfca256d04e3f",  // MD5 z "user123"
                Role.USER
        ));
    }

    @Override
    public User findByLogin(String login) {
        for (User user : this.users) {
            if (user.getLogin().equals(login)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public List<User> findAll() {
        return this.users;
    }
}
