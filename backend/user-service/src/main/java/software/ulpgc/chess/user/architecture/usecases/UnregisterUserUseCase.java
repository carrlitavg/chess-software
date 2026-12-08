package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.UserStore;

public class UnregisterUserUseCase {
    private final UserStore store;

    public UnregisterUserUseCase(UserStore store) {
        this.store = store;
    }

    public void execute(String id, String password) {
        if (!userOf(id).hasPassword(password)) {
            throw new WrongPasswordException("Wrong password for user: " + id);
        }
        store.delete(id);
    }

    private User userOf(String id) {
        return store.load(id);
    }
}
