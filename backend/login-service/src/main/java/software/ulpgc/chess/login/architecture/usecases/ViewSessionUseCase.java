package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Session;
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
        if (!isValid(sessionOf(id))) {
            throw new SessionNotFoundException("Session not found: " + id);
        }
        sessionStore.save(sessionOf(id).touchedAt(now()));
        return sessionOf(id).userId();
    }

    private Session sessionOf(String id) {
        return sessionStore.load(id);
    }

    private boolean isValid(Session session) {
        return !session.isExpiredAt(now()) && exists(session.userId());
    }

    private boolean exists(String userId) {
        return credentialsStore.loadAll().stream().anyMatch(credentials -> credentials.id().equals(userId));
    }

    private long now() {
        return System.currentTimeMillis();
    }
}
