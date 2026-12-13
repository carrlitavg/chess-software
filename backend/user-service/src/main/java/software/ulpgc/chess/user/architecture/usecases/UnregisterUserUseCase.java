package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.PasswordHasher;
import software.ulpgc.chess.user.architecture.ports.UserStore;

public class UnregisterUserUseCase {
    private final UserStore store;
    private final PasswordHasher hasher;

    public UnregisterUserUseCase(UserStore store, PasswordHasher hasher) {
        this.store = store;
        this.hasher = hasher;
    }

    public void execute(String id, String password) {
        if (!hasher.matches(password, userOf(id).password())) {
            throw new WrongPasswordException("Wrong password for user: " + id);
        }
        store.delete(id);
    }

    private User userOf(String id) {
        return store.load(id);
    }
}
