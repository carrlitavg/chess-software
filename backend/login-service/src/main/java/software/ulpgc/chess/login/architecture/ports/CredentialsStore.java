package software.ulpgc.chess.login.architecture.ports;

import software.ulpgc.chess.login.architecture.model.Credentials;

import java.util.List;

public interface CredentialsStore {
    void save(Credentials credentials);
    Credentials load(String id);
    List<Credentials> loadAll();
    void delete(String id);
}
