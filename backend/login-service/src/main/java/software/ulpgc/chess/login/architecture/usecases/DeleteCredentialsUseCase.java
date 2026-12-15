package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;
import software.ulpgc.chess.login.architecture.ports.PasswordHasher;

public class DeleteCredentialsUseCase {
    private final CredentialsStore store;
    private final PasswordHasher hasher;

    public DeleteCredentialsUseCase(CredentialsStore store, PasswordHasher hasher) {
        this.store = store;
        this.hasher = hasher;
    }

    public void execute(String id, String password) {
        if (!hasher.matches(password, credentialsOf(id).password())) {
            throw new WrongCredentialsException("Wrong password for user: " + id);
        }
        store.delete(id);
    }

    private Credentials credentialsOf(String id) {
        return store.load(id);
    }
}
