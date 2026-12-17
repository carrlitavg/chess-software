package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Session;
import software.ulpgc.chess.login.architecture.ports.SessionStore;

import java.util.LinkedHashMap;
import java.util.Map;

public class FakeSessionStore implements SessionStore {
    private final Map<String, Session> sessions = new LinkedHashMap<>();

    @Override
    public void save(Session session) {
        sessions.put(session.id(), session);
    }

    @Override
    public Session load(String id) {
        if (!sessions.containsKey(id)) {
            throw new SessionNotFoundException("Session not found: " + id);
        }
        return sessions.get(id);
    }

    @Override
    public void delete(String id) {
        sessions.remove(id);
    }
}
