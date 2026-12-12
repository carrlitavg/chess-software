package software.ulpgc.chess.login.architecture.ports;

import software.ulpgc.chess.login.architecture.model.Credentials;

import java.util.List;

public interface CredentialsStore {
    List<Credentials> loadAll();
}
