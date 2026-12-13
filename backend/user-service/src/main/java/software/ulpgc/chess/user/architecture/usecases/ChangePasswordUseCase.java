package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.PasswordHasher;
import software.ulpgc.chess.user.architecture.ports.UserStore;

public class ChangePasswordUseCase {
    private final UserStore store;
    private final PasswordHasher hasher;

    public ChangePasswordUseCase(UserStore store, PasswordHasher hasher) {
        this.store = store;
        this.hasher = hasher;
    }

    public void execute(String id, String oldPassword, String newPassword) {
        if (!hasher.matches(oldPassword, userOf(id).password())) {
            throw new WrongPasswordException("Wrong password for user: " + id);
        }
        store.save(userOf(id).withPassword(hasher.hash(newPassword)));
    }

    private User userOf(String id) {
        return store.load(id);
    }
}
