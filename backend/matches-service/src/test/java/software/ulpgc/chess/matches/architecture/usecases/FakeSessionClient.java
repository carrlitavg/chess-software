package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.matches.architecture.ports.SessionClient;

public class FakeSessionClient implements SessionClient {
    @Override
    public String playerIdOf(String sessionId) {
        if (sessionId.equals("invalid")) {
            throw new InvalidSessionException("Invalid session");
        }
        return sessionId;
    }
}
