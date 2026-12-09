package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.UserStore;

public class ChangePasswordUseCase {
    private final UserStore store;

    public ChangePasswordUseCase(UserStore store) {
        this.store = store;
    }

    public void execute(String id, String oldPassword, String newPassword) {
        if (!userOf(id).hasPassword(oldPassword)) {
            throw new WrongPasswordException("Wrong password for user: " + id);
        }
        store.save(userOf(id).withPassword(newPassword));
    }

    private User userOf(String id) {
        return store.load(id);
    }
}
