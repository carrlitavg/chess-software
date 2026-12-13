package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.model.Session;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;
import software.ulpgc.chess.login.architecture.ports.PasswordHasher;
import software.ulpgc.chess.login.architecture.ports.SessionStore;

import java.util.UUID;

public class LoginUseCase {
    private final CredentialsStore credentialsStore;
    private final SessionStore sessionStore;
    private final PasswordHasher hasher;

    public LoginUseCase(CredentialsStore credentialsStore, SessionStore sessionStore, PasswordHasher hasher) {
        this.credentialsStore = credentialsStore;
        this.sessionStore = sessionStore;
        this.hasher = hasher;
    }

    public String execute(String username, String password) {
        Session session = new Session(UUID.randomUUID().toString(), userIdOf(username, password), System.currentTimeMillis());
        sessionStore.save(session);
        return session.id();
    }

    private String userIdOf(String username, String password) {
        return credentialsStore.loadAll().stream()
                .filter(credentials -> credentials.hasUsername(username) && hasher.matches(password, credentials.password()))
                .map(Credentials::id)
                .findFirst()
                .orElseThrow(() -> new WrongCredentialsException("Wrong username or password"));
    }
}
