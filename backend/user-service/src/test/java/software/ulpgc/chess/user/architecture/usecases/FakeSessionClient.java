package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.user.architecture.ports.SessionClient;

public class FakeSessionClient implements SessionClient {
    @Override
    public String userIdOf(String sessionId) {
        if (!sessionId.equals("session1")) {
            throw new InvalidSessionException("Invalid session");
        }
        return "user1";
    }
}
