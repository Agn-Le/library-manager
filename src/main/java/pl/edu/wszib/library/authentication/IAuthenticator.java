package pl.edu.wszib.library.authentication;

import pl.edu.wszib.library.model.User;

public interface IAuthenticator {
    boolean authenticate(String login, String password);
    User getLoggedUser();
    void logout();
}
