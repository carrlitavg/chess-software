package software.ulpgc.chess.login.architecture.ports;

import software.ulpgc.chess.login.architecture.model.Session;

public interface SessionStore {
    void save(Session session);
    Session load(String id);
    void delete(String id);
}
