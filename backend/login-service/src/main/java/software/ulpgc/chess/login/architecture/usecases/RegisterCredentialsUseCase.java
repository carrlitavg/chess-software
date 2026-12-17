package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.domain.CredentialsTakenException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;
import software.ulpgc.chess.login.architecture.ports.PasswordHasher;

public class RegisterCredentialsUseCase {
    private final CredentialsStore store;
    private final PasswordHasher hasher;

    public RegisterCredentialsUseCase(CredentialsStore store, PasswordHasher hasher) {
        this.store = store;
        this.hasher = hasher;
    }

    public void execute(String userId, String username, String password) {
        if (isTaken(userId, username)) {
            throw new CredentialsTakenException("Credentials already taken: " + username);
        }
        store.save(new Credentials(userId, username, hasher.hash(password)));
    }

    private boolean isTaken(String userId, String username) {
        return store.loadAll().stream()
                .anyMatch(credentials -> credentials.id().equals(userId) || credentials.hasUsername(username));
    }
}
