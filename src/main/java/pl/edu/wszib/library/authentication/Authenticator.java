package pl.edu.wszib.library.authentication;

import lombok.RequiredArgsConstructor;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Component;
import pl.edu.wszib.library.model.User;
import pl.edu.wszib.library.database.IUserRepository;

@Component
@RequiredArgsConstructor
public class Authenticator implements IAuthenticator {

    private final IUserRepository userRepository;
    private User loggedUser = null;

    @Override
    public boolean authenticate(String login, String password) {
        User user = this.userRepository.findByLogin(login);

        if (user == null) {
            return false;
        }

        String hashedPassword = DigestUtils.md5Hex(password);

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
