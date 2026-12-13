package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;
import software.ulpgc.chess.login.architecture.ports.SessionStore;

public class ViewSessionUseCase {
    private final SessionStore sessionStore;
    private final CredentialsStore credentialsStore;

    public ViewSessionUseCase(SessionStore sessionStore, CredentialsStore credentialsStore) {
        this.sessionStore = sessionStore;
        this.credentialsStore = credentialsStore;
    }

    public String execute(String id) {
        if (!exists(userIdOf(id))) {
            throw new SessionNotFoundException("Session not found: " + id);
        }
        return userIdOf(id);
    }

    private String userIdOf(String id) {
        return sessionStore.load(id).userId();
    }

    private boolean exists(String userId) {
        return credentialsStore.loadAll().stream().anyMatch(credentials -> credentials.id().equals(userId));
    }
}
