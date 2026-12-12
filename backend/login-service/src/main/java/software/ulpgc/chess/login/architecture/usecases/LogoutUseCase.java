package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.model.Session;
import software.ulpgc.chess.login.architecture.ports.SessionStore;

public class LogoutUseCase {
    private final SessionStore store;

    public LogoutUseCase(SessionStore store) {
        this.store = store;
    }

    public void execute(String id) {
        store.delete(sessionOf(id).id());
    }

    private Session sessionOf(String id) {
        return store.load(id);
    }
}
