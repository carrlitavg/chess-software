package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;

import java.util.List;

public class FakeCredentialsStore implements CredentialsStore {
    @Override
    public List<Credentials> loadAll() {
        return List.of(new Credentials("user1", "Carlita", "hashed-1234"));
    }
}
