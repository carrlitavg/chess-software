package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.CredentialsClient;
import software.ulpgc.chess.user.architecture.ports.UserStore;

public class UnregisterUserUseCase {
    private final UserStore store;
    private final CredentialsClient credentialsClient;

    public UnregisterUserUseCase(UserStore store, CredentialsClient credentialsClient) {
        this.store = store;
        this.credentialsClient = credentialsClient;
    }

    public void execute(String id, String password) {
        credentialsClient.delete(userOf(id).id(), password);
        store.delete(id);
    }

    private User userOf(String id) {
        return store.load(id);
    }
}
