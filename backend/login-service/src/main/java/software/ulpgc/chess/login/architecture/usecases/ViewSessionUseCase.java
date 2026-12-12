package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.ports.SessionStore;

public class ViewSessionUseCase {
    private final SessionStore store;

    public ViewSessionUseCase(SessionStore store) {
        this.store = store;
    }

    public String execute(String id) {
        return store.load(id).userId();
    }
}
