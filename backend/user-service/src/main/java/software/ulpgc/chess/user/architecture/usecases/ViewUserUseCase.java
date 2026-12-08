package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.UserStore;

public class ViewUserUseCase {
    private final UserStore store;

    public ViewUserUseCase(UserStore store) {
        this.store = store;
    }

    public User execute(String id) {
        return store.load(id);
    }
}
