package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;
import software.ulpgc.chess.login.architecture.ports.PasswordHasher;

public class ChangePasswordUseCase {
    private final CredentialsStore store;
    private final PasswordHasher hasher;

    public ChangePasswordUseCase(CredentialsStore store, PasswordHasher hasher) {
        this.store = store;
        this.hasher = hasher;
    }

    public void execute(String id, String oldPassword, String newPassword) {
        if (!hasher.matches(oldPassword, credentialsOf(id).password())) {
            throw new WrongCredentialsException("Wrong password for user: " + id);
        }
        store.save(credentialsOf(id).withPassword(hasher.hash(newPassword)));
    }

    private Credentials credentialsOf(String id) {
        return store.load(id);
    }
}
