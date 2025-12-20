package pl.edu.wszib.library.database;

import org.springframework.stereotype.Component;
import pl.edu.wszib.library.model.Role;
import pl.edu.wszib.library.model.User;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserRepository implements IUserRepository {

    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        this.users.add(new User(
                "admin",
                "0192023a7bbd73250516f069df18b500",  // "admin123"
                Role.ADMIN
        ));
        this.users.add(new User(
                "user",
                "6ad14ba9986e3615423dfca256d04e3f",  //  "user123"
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
