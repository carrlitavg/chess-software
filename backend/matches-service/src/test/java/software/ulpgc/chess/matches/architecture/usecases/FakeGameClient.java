package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.ports.GameClient;

public class FakeGameClient implements GameClient {
    @Override
    public String create() {
        return "game1";
    }
}
