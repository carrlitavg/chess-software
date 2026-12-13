package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.SessionClient;
import software.ulpgc.chess.user.architecture.ports.UserStore;

public class UpdateProfileUseCase {
    private final UserStore store;
    private final SessionClient sessionClient;

    public UpdateProfileUseCase(UserStore store, SessionClient sessionClient) {
        this.store = store;
        this.sessionClient = sessionClient;
    }

    public void execute(String id, String sessionId, String name, Gender gender, int age, String photo) {
        if (!sessionClient.userIdOf(sessionId).equals(id)) {
            throw new InvalidSessionException("Invalid session for user: " + id);
        }
        store.save(userOf(id).withProfile(name, gender, age, photo));
    }

    private User userOf(String id) {
        return store.load(id);
    }
}
