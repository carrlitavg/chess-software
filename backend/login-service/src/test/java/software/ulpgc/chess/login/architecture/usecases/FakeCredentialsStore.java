package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.domain.CredentialsNotFoundException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FakeCredentialsStore implements CredentialsStore {
    private final Map<String, Credentials> credentials = new LinkedHashMap<>();

    @Override
    public void save(Credentials credentials) {
        this.credentials.put(credentials.id(), credentials);
    }

    @Override
    public Credentials load(String id) {
        if (!credentials.containsKey(id)) {
            throw new CredentialsNotFoundException("Credentials not found: " + id);
        }
        return credentials.get(id);
    }

    @Override
    public List<Credentials> loadAll() {
        return new ArrayList<>(credentials.values());
    }

    @Override
    public void delete(String id) {
        credentials.remove(id);
    }
}
